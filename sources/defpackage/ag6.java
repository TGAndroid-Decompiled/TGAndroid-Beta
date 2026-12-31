package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ag6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ag6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag6.a():void");
    }

    private final void b() {
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement executeFast;
        wi7 wi7Var = (wi7) this.c;
        fac facVar = (fac) this.d;
        long j = this.b;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                wi7Var.b.beginTransaction();
                thc g0 = wi7Var.g0(facVar.id, j);
                a77.a(facVar, g0);
                int i = 0;
                while (true) {
                    sQLiteDatabase = wi7Var.b;
                    if (i >= 2) {
                        break;
                    }
                    if (i == 0) {
                        executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?");
                    } else {
                        executeFast = sQLiteDatabase.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                    }
                    try {
                        executeFast.requery();
                        NativeByteBuffer c = a77.c(g0);
                        if (c != null) {
                            executeFast.bindByteBuffer(1, c);
                        } else {
                            executeFast.bindNull(1);
                        }
                        executeFast.bindInteger(2, facVar.id);
                        executeFast.bindLong(3, j);
                        executeFast.step();
                        executeFast.dispose();
                        if (c != null) {
                            c.reuse();
                        }
                        i++;
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = executeFast;
                        wi7Var.p(e, true);
                        SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = executeFast;
                        SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                }
                sQLiteDatabase.commitTransaction();
                SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.commitTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private final void c() {
        sn8 sn8Var = (sn8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        sn8Var.b(false);
    }

    private final void d() {
        kh9 kh9Var = (kh9) this.c;
        TLObject tLObject = (TLObject) this.d;
        long j = kh9Var.l;
        long j2 = this.b;
        if (j == j2) {
            kh9Var.l = 0L;
        }
        if (tLObject instanceof rqd) {
            rqd rqdVar = (rqd) tLObject;
            if (!rqdVar.attributes.isEmpty()) {
                int i = kh9Var.a;
                ArrayList<hwc> arrayList = rqdVar.attributes;
                long j3 = rqdVar.attributes_hash;
                kh9.l(i).put(Long.valueOf(j2), new ih9(arrayList, j3));
                wi7 c0 = wi7.c0(i);
                c0.a.b(new k50(arrayList, c0, j2, j3, (byte) 13));
                if (kh9Var.m() == j2) {
                    kh9Var.z();
                    yjf yjfVar = kh9Var.d;
                    if (yjfVar != null) {
                        yjfVar.a(Boolean.FALSE);
                    }
                }
            }
        }
    }

    private final void e() {
        long j;
        qr9 qr9Var = (qr9) this.c;
        long j2 = this.b;
        st9 W1 = ((z77) this.d).W1(rt9.a(j2));
        long[] jArr = (long[]) rt9.a.get(Long.valueOf(j2));
        if (jArr != null) {
            j = jArr[1];
        } else {
            j = 0;
        }
        if (W1 != null) {
            qr9Var.a = W1;
        }
        if (j > 0 && qr9Var.b > 0) {
            qr9Var.b = j;
        }
    }

    private final void f() {
        zr9 zr9Var = (zr9) this.c;
        zr9Var.H1 = this.b;
        ((Runnable) this.d).run();
        zr9Var.H1 = 0L;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag6.run():void");
    }

    public ag6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
