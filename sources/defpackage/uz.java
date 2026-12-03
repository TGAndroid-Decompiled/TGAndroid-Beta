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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class uz implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public uz(cda cdaVar, s87 s87Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 11;
        this.d = cdaVar;
        this.e = s87Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        oj7 oj7Var = (oj7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        zl6 zl6Var = oj7Var.K;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                oj7Var.b.beginTransaction();
                executeFast = oj7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = uh3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    zl6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = uh3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    zl6Var.l(m);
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
            oj7Var.b.commitTransaction();
            if (!z2) {
                oj7Var.m(1);
            }
            oj7Var.u1(false);
            SQLiteDatabase sQLiteDatabase = oj7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            oj7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = oj7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = oj7Var.b;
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
        a61 a61Var = (a61) this.d;
        a61Var.setLoading(true);
        TL_stars.TL_fulfillStarsSubscription tL_fulfillStarsSubscription = new TL_stars.TL_fulfillStarsSubscription();
        tL_fulfillStarsSubscription.subscription_id = ((TL_stars.StarsSubscription) this.e).id;
        tL_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
        int i = this.c;
        ConnectionsManager.getInstance(i).sendRequest(tL_fulfillStarsSubscription, new ng(a61Var, (ky0[]) this.f, i, this.b, (byte) 6));
    }

    private final void c() {
        TL_stories.StoryItem storyItem;
        wbb wbbVar = (wbb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = wbbVar.a;
        HashSet hashSet = wbbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            yg7.s1(i).i4(tL_stories_stories.users, false);
            yg7.s1(i).b4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        wbbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = yg7.s1(i).y1(j);
            tL_updateStory.story = storyItem;
            wbbVar.b0(tL_updateStory);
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
        wbbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void d() {
        String str;
        String str2;
        aqb aqbVar = (aqb) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        zl6 zl6Var = aqbVar.l;
        zl6 zl6Var2 = aqbVar.k;
        zl6 zl6Var3 = aqbVar.j;
        if (this.c == aqbVar.c) {
            long j = this.b;
            zl6Var3.k(j, arrayList);
            zl6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) zl6Var.f(j);
            zl6Var.l(j);
            if (j == aqbVar.d) {
                n17 n17Var = aqbVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) zl6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) zl6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        n17Var.v0(arrayList5);
                        a17 a17Var = (a17) n17Var.b;
                        if (uh3.D(j)) {
                            TLRPC.User user = (TLRPC.User) aqbVar.h.f(j);
                            if (user != null) {
                                str2 = ix2.m(0, user.first_name, user.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            a17Var.a.setQueueTitle(str2);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) aqbVar.i.f(-j);
                            if (chat != null) {
                                str = chat.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            a17Var.a.setQueueTitle(str);
                        }
                        s87 s87Var = (s87) arrayList4.get(0);
                        nz3 nz3Var = new nz3((byte) 20);
                        nz3Var.H((long) (s87Var.L0() * 1000.0d));
                        nz3Var.K("android.media.metadata.ARTIST", s87Var.w1(true));
                        nz3Var.K("android.media.metadata.TITLE", s87Var.y1(true));
                        n17Var.s0(new MediaMetadataCompat((Bundle) nz3Var.b));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz.run():void");
    }

    public uz(tq0 tq0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = tq0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public uz(nxa nxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i) {
        this.a = (byte) 9;
        this.d = nxaVar;
        this.e = tL_starGiftUnique;
        this.b = j;
        this.f = str;
        this.c = i;
    }

    public uz(Context context, int i, sy4 sy4Var, long j, m05 m05Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = sy4Var;
        this.b = j;
        this.f = m05Var;
    }

    public uz(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public uz(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public uz(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public uz(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
