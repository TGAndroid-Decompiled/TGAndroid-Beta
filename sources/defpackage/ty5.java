package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class ty5 {
    public static final s06[] d;
    public final String a;
    public final ThreadLocal b;
    public final fp8 c;

    static {
        k19 k19Var = new k19(ua1.NO_RECEIVER, ty5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        fd9.a.getClass();
        d = new s06[]{k19Var};
    }

    public ty5(Context context, String str) {
        fp8 fp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        fx6 fx6Var = new fx6(new hu4(this) {
            public final ty5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                ty5 ty5Var = this.b;
                switch (b) {
                    case 0:
                        hy2 hy2Var = (hy2) obj;
                        hy2Var.getClass();
                        String b2 = fd9.a(ty5.class).b();
                        Log.w(b2, "CorruptionException in " + ty5Var.a + " DataStore running in process " + Process.myPid(), hy2Var);
                        return new in7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ty5Var.a;
                        LinkedHashSet linkedHashSet = dma.a;
                        linkedHashSet.getClass();
                        return am2.a(new bma(context2, str2, ema.a, new i83(linkedHashSet, null, (byte) 3), new ajb(3, null)));
                }
            }
        }, (byte) 19);
        hu4 hu4Var = new hu4(this) {
            public final ty5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                ty5 ty5Var = this.b;
                switch (b) {
                    case 0:
                        hy2 hy2Var = (hy2) obj;
                        hy2Var.getClass();
                        String b2 = fd9.a(ty5.class).b();
                        Log.w(b2, "CorruptionException in " + ty5Var.a + " DataStore running in process " + Process.myPid(), hy2Var);
                        return new in7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ty5Var.a;
                        LinkedHashSet linkedHashSet = dma.a;
                        linkedHashSet.getClass();
                        return am2.a(new bma(context2, str2, ema.a, new i83(linkedHashSet, null, (byte) 3), new ajb(3, null)));
                }
            }
        };
        sd3 sd3Var = br3.a;
        rc3 rc3Var = rc3.c;
        zy5 zy5Var = new zy5();
        rc3Var.getClass();
        fx2 a = arh.a(rqh.c(rc3Var, zy5Var));
        x56 x56Var = new x56(str, fx6Var, hu4Var, a);
        d[0].getClass();
        fp8 fp8Var2 = (fp8) x56Var.c;
        if (fp8Var2 == null) {
            synchronized (x56Var.b) {
                if (((fp8) x56Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    gp8 gp8Var = new gp8((byte) 0, applicationContext, x56Var);
                    x56Var.c = new fp8(new fp8(new a93(new sf4(hsi.d, qf4.c, new rf4(gp8Var, (byte) 2)), am2.a(new gj1((List) hu4Var.invoke(applicationContext), null, (byte) 3)), fx6Var, a)));
                }
                fp8Var = (fp8) x56Var.c;
                fp8Var.getClass();
            }
            fp8Var2 = fp8Var;
        }
        this.c = fp8Var2;
    }

    public final void a(hu4 hu4Var) {
        in7 in7Var = (in7) v4h.a(new gj1(this, hu4Var, null, (byte) 6));
    }

    public final Object b(hp8 hp8Var, Long l) {
        hp8Var.getClass();
        return v4h.a(new ry5(this, hp8Var, l, null, (byte) 0));
    }
}
