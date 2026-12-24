package defpackage;

import android.content.Context;
import android.os.Bundle;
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
public final class m10 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public m10(eqa eqaVar, fi7 fi7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = eqaVar;
        this.e = fi7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        et7 et7Var = (et7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        mv6 mv6Var = et7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                et7Var.b.beginTransaction();
                executeFast = et7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = km3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    mv6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = km3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    mv6Var.l(m);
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
            et7Var.b.commitTransaction();
            if (!z2) {
                et7Var.m(1);
            }
            et7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = et7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            et7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = et7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = et7Var.b;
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
        upb upbVar = (upb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = upbVar.a;
        HashSet hashSet = upbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pq7.v1(i).o4(tL_stories_stories.users, false);
            pq7.v1(i).h4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        upbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = pq7.v1(i).B1(j);
            tL_updateStory.story = storyItem;
            upbVar.b0(tL_updateStory);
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
        upbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        String str;
        String str2;
        l4c l4cVar = (l4c) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        mv6 mv6Var = l4cVar.l;
        mv6 mv6Var2 = l4cVar.k;
        mv6 mv6Var3 = l4cVar.j;
        if (this.c == l4cVar.c) {
            long j = this.b;
            mv6Var3.k(j, arrayList);
            mv6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) mv6Var.f(j);
            mv6Var.l(j);
            if (j == l4cVar.d) {
                bb7 bb7Var = l4cVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) mv6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) mv6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        bb7Var.w0(arrayList5);
                        oa7 oa7Var = (oa7) bb7Var.b;
                        if (km3.D(j)) {
                            TLRPC.User user = (TLRPC.User) l4cVar.h.f(j);
                            if (user != null) {
                                str2 = j03.m(0, user.first_name, user.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            oa7Var.a.setQueueTitle(str2);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) l4cVar.i.f(-j);
                            if (chat != null) {
                                str = chat.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            oa7Var.a.setQueueTitle(str);
                        }
                        fi7 fi7Var = (fi7) arrayList4.get(0);
                        ei3 ei3Var = new ei3((byte) 23);
                        ei3Var.R0((long) (fi7Var.P0() * 1000.0d));
                        ei3Var.S0("android.media.metadata.ARTIST", fi7Var.A1(true));
                        ei3Var.S0("android.media.metadata.TITLE", fi7Var.C1(true));
                        bb7Var.u0(new MediaMetadataCompat((Bundle) ei3Var.a));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m10.run():void");
    }

    public m10(vs0 vs0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = vs0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public m10(Context context, int i, i55 i55Var, long j, i85 i85Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = i55Var;
        this.b = j;
        this.f = i85Var;
    }

    public m10(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public m10(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public m10(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public m10(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
