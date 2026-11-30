package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class bw5 {
    public static final hy5[] d;
    public final String a;
    public final ThreadLocal b;
    public final zl8 c;

    static {
        oy8 oy8Var = new oy8(u91.NO_RECEIVER, bw5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ab9.a.getClass();
        d = new hy5[]{oy8Var};
    }

    public bw5(Context context, String str) {
        zl8 zl8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        r29 r29Var = new r29(new rs4(this) {
            public final bw5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                bw5 bw5Var = this.b;
                switch (b) {
                    case 0:
                        iy2 iy2Var = (iy2) obj;
                        iy2Var.getClass();
                        String b2 = ab9.a(bw5.class).b();
                        Log.w(b2, "CorruptionException in " + bw5Var.a + " DataStore running in process " + Process.myPid(), iy2Var);
                        return new bl7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = bw5Var.a;
                        LinkedHashSet linkedHashSet = cma.a;
                        linkedHashSet.getClass();
                        return cm2.a(new ama(context2, str2, dma.a, new f83(linkedHashSet, null, (byte) 3), new oib(3, null)));
                }
            }
        }, (byte) 3);
        rs4 rs4Var = new rs4(this) {
            public final bw5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                bw5 bw5Var = this.b;
                switch (b) {
                    case 0:
                        iy2 iy2Var = (iy2) obj;
                        iy2Var.getClass();
                        String b2 = ab9.a(bw5.class).b();
                        Log.w(b2, "CorruptionException in " + bw5Var.a + " DataStore running in process " + Process.myPid(), iy2Var);
                        return new bl7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = bw5Var.a;
                        LinkedHashSet linkedHashSet = cma.a;
                        linkedHashSet.getClass();
                        return cm2.a(new ama(context2, str2, dma.a, new f83(linkedHashSet, null, (byte) 3), new oib(3, null)));
                }
            }
        };
        zc3 zc3Var = lp3.a;
        zb3 zb3Var = zb3.c;
        hw5 hw5Var = new hw5();
        zb3Var.getClass();
        gx2 a = uge.a(x1e.c(zb3Var, hw5Var));
        l36 l36Var = new l36(str, r29Var, rs4Var, a);
        d[0].getClass();
        zl8 zl8Var2 = (zl8) l36Var.c;
        if (zl8Var2 == null) {
            synchronized (l36Var.b) {
                if (((zl8) l36Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    am8 am8Var = new am8((byte) 0, applicationContext, l36Var);
                    l36Var.c = new zl8(new zl8(new x83(new xd4(rlf.d, vd4.c, new wd4(am8Var, (byte) 2)), cm2.a(new ki1((List) rs4Var.invoke(applicationContext), null, (byte) 3)), r29Var, a)));
                }
                zl8Var = (zl8) l36Var.c;
                zl8Var.getClass();
            }
            zl8Var2 = zl8Var;
        }
        this.c = zl8Var2;
    }

    public final void a(rs4 rs4Var) {
        bl7 bl7Var = (bl7) vwd.a(new ki1(this, rs4Var, null, (byte) 6));
    }

    public final Object b(bm8 bm8Var, Long l) {
        bm8Var.getClass();
        return vwd.a(new zv5(this, bm8Var, l, null, (byte) 0));
    }
}
