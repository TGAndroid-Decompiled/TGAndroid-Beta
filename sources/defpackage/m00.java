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
public final class m00 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public m00(noa noaVar, ug7 ug7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = noaVar;
        this.e = ug7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        sr7 sr7Var = (sr7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        cu6 cu6Var = sr7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                sr7Var.b.beginTransaction();
                executeFast = sr7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = gl3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    cu6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = gl3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    cu6Var.l(m);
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
            sr7Var.b.commitTransaction();
            if (!z2) {
                sr7Var.m(1);
            }
            sr7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = sr7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            sr7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = sr7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = sr7Var.b;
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
        vnb vnbVar = (vnb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = vnbVar.a;
        HashSet hashSet = vnbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ep7.s1(i).k4(tL_stories_stories.users, false);
            ep7.s1(i).d4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        vnbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = ep7.s1(i).y1(j);
            tL_updateStory.story = storyItem;
            vnbVar.b0(tL_updateStory);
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
        vnbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        String str;
        String str2;
        k2c k2cVar = (k2c) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        cu6 cu6Var = k2cVar.l;
        cu6 cu6Var2 = k2cVar.k;
        cu6 cu6Var3 = k2cVar.j;
        if (this.c == k2cVar.c) {
            long j = this.b;
            cu6Var3.k(j, arrayList);
            cu6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) cu6Var.f(j);
            cu6Var.l(j);
            if (j == k2cVar.d) {
                p97 p97Var = k2cVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) cu6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) cu6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        p97Var.v0(arrayList5);
                        c97 c97Var = (c97) p97Var.b;
                        if (gl3.D(j)) {
                            TLRPC.User user = (TLRPC.User) k2cVar.h.f(j);
                            if (user != null) {
                                str2 = gz2.m(0, user.first_name, user.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            c97Var.a.setQueueTitle(str2);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) k2cVar.i.f(-j);
                            if (chat != null) {
                                str = chat.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            c97Var.a.setQueueTitle(str);
                        }
                        ug7 ug7Var = (ug7) arrayList4.get(0);
                        ah3 ah3Var = new ah3((byte) 25);
                        ah3Var.M0((long) (ug7Var.M0() * 1000.0d));
                        ah3Var.N0("android.media.metadata.ARTIST", ug7Var.x1(true));
                        ah3Var.N0("android.media.metadata.TITLE", ug7Var.z1(true));
                        p97Var.t0(new MediaMetadataCompat((Bundle) ah3Var.a));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m00.run():void");
    }

    public m00(vr0 vr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = vr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public m00(Context context, int i, e45 e45Var, long j, a75 a75Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = e45Var;
        this.b = j;
        this.f = a75Var;
    }

    public m00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public m00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public m00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public m00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
