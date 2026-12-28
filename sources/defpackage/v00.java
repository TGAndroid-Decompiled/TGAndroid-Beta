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
public final class v00 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v00(vfa vfaVar, xa7 xa7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = vfaVar;
        this.e = xa7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        xl7 xl7Var = (xl7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        xo6 xo6Var = xl7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                xl7Var.b.beginTransaction();
                executeFast = xl7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    q0c q0cVar = (q0c) arrayList.get(i2);
                    long n = fj3.n(q0cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, q0cVar.folder_id);
                    if (q0cVar.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    xo6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    b4c b4cVar = (b4c) arrayList2.get(i3);
                    long m = fj3.m(b4cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, b4cVar.folder_id);
                    if (b4cVar.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    xo6Var.l(m);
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
            xl7Var.b.commitTransaction();
            if (!z2) {
                xl7Var.m(1);
            }
            xl7Var.y1(false);
            SQLiteDatabase sQLiteDatabase = xl7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            xl7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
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
        deb debVar = (deb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = debVar.a;
        HashSet hashSet = debVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            uhd uhdVar = (uhd) tLObject;
            gj7.w1(i).q4(uhdVar.users, false);
            gj7.w1(i).j4(uhdVar.chats, false);
            for (int i3 = 0; i3 < uhdVar.stories.size(); i3++) {
                if (uhdVar.stories.get(i3).id == i2) {
                    storyItem = uhdVar.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        debVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            ?? tLObject2 = new TLObject();
            tLObject2.peer = gj7.w1(i).C1(j);
            tLObject2.story = storyItem;
            debVar.b0(tLObject2);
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
        debVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        String str;
        String str2;
        dfe dfeVar = (dfe) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        xo6 xo6Var = dfeVar.l;
        xo6 xo6Var2 = dfeVar.k;
        xo6 xo6Var3 = dfeVar.j;
        if (this.c == dfeVar.c) {
            long j = this.b;
            xo6Var3.k(j, arrayList);
            xo6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) xo6Var.f(j);
            xo6Var.l(j);
            if (j == dfeVar.d) {
                w37 w37Var = dfeVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) xo6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) xo6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        w37Var.l0(arrayList5);
                        j37 j37Var = (j37) w37Var.b;
                        if (fj3.D(j)) {
                            qzc qzcVar = (qzc) dfeVar.h.f(j);
                            if (qzcVar != null) {
                                str2 = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            j37Var.a.setQueueTitle(str2);
                        } else {
                            tub tubVar = (tub) dfeVar.i.f(-j);
                            if (tubVar != null) {
                                str = tubVar.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            j37Var.a.setQueueTitle(str);
                        }
                        xa7 xa7Var = (xa7) arrayList4.get(0);
                        wz6 wz6Var = new wz6();
                        wz6Var.i((long) (xa7Var.P0() * 1000.0d));
                        wz6Var.j("android.media.metadata.ARTIST", xa7Var.B1(true));
                        wz6Var.j("android.media.metadata.TITLE", xa7Var.D1(true));
                        w37Var.j0(new MediaMetadataCompat(wz6Var.a));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v00.run():void");
    }

    public v00(sr0 sr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = sr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public v00(Context context, int i, c15 c15Var, long j, b45 b45Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = c15Var;
        this.b = j;
        this.f = b45Var;
    }

    public v00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public v00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public v00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public v00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
