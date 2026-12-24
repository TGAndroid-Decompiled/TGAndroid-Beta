package defpackage;

import android.content.Context;
import android.support.v4.media.MediaMetadataCompat;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class h00 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public h00(pia piaVar, fc7 fc7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = piaVar;
        this.e = fc7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        en7 en7Var = (en7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        kp6 kp6Var = en7Var.K;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                en7Var.b.beginTransaction();
                executeFast = en7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (arrayList != null) {
                int size = arrayList.size();
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.TL_folderPeer tL_folderPeer = (TLRPC.TL_folderPeer) arrayList.get(i2);
                    long n = qi3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    kp6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = qi3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    kp6Var.l(m);
                }
            } else {
                executeFast.requery();
                executeFast.bindInteger(1, i);
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                executeFast.bindInteger(2, 0);
                executeFast.bindLong(3, j);
                executeFast.step();
                z2 = z;
            }
            executeFast.dispose();
            en7Var.b.commitTransaction();
            if (!z2) {
                en7Var.m(1);
            }
            en7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = en7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            en7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = en7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = en7Var.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        TL_stories.StoryItem storyItem;
        yhb yhbVar = (yhb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = yhbVar.a;
        HashSet hashSet = yhbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pk7.u1(i).m4(tL_stories_stories.users, false);
            pk7.u1(i).f4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        yhbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = pk7.u1(i).A1(j);
            tL_updateStory.story = storyItem;
            yhbVar.b0(tL_updateStory);
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2.endsWith(":" + j + ":" + i2)) {
                hashSet.remove(str2);
                break;
            }
        }
        hashSet.add(str);
        yhbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        String str;
        String str2;
        rwb rwbVar = (rwb) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        kp6 kp6Var = rwbVar.l;
        kp6 kp6Var2 = rwbVar.k;
        kp6 kp6Var3 = rwbVar.j;
        if (this.c == rwbVar.c) {
            long j = this.b;
            kp6Var3.k(j, arrayList);
            kp6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) kp6Var.f(j);
            kp6Var.l(j);
            if (j == rwbVar.d) {
                b57 b57Var = rwbVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) kp6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) kp6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        b57Var.t0(arrayList5);
                        o47 o47Var = (o47) b57Var.b;
                        if (qi3.D(j)) {
                            TLRPC.User user = (TLRPC.User) rwbVar.h.f(j);
                            if (user != null) {
                                str2 = yx2.m(0, user.first_name, user.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            o47Var.a.setQueueTitle(str2);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) rwbVar.i.f(-j);
                            if (chat != null) {
                                str = chat.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            o47Var.a.setQueueTitle(str);
                        }
                        fc7 fc7Var = (fc7) arrayList4.get(0);
                        y07 y07Var = new y07();
                        y07Var.i((long) (fc7Var.P0() * 1000.0d));
                        y07Var.j("android.media.metadata.ARTIST", fc7Var.A1(true));
                        y07Var.j("android.media.metadata.TITLE", fc7Var.C1(true));
                        b57Var.r0(new MediaMetadataCompat(y07Var.a));
                    }
                }
            }
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ((Runnable) arrayList3.get(i)).run();
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h00.run():void");
    }

    public h00(dr0 dr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = dr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public h00(Context context, int i, h05 h05Var, long j, g35 g35Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = h05Var;
        this.b = j;
        this.f = g35Var;
    }

    public h00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public h00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public h00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public h00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
