package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class ex5 {
    public static final kz5[] d;
    public final String a;
    public final ThreadLocal b;
    public final in8 c;

    static {
        xz8 xz8Var = new xz8(u91.NO_RECEIVER, ex5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        hc9.a.getClass();
        d = new kz5[]{xz8Var};
    }

    public ex5(Context context, String str) {
        in8 in8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        eb9 eb9Var = new eb9(new ws4(this) {
            public final ex5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                ex5 ex5Var = this.b;
                switch (b) {
                    case 0:
                        ky2 ky2Var = (ky2) obj;
                        ky2Var.getClass();
                        String b2 = hc9.a(ex5.class).b();
                        Log.w(b2, "CorruptionException in " + ex5Var.a + " DataStore running in process " + Process.myPid(), ky2Var);
                        return new dm7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ex5Var.a;
                        LinkedHashSet linkedHashSet = jna.a;
                        linkedHashSet.getClass();
                        return dm2.a(new hna(context2, str2, kna.a, new i83(linkedHashSet, null, (byte) 3), new vjb(3, null)));
                }
            }
        }, (byte) 1);
        ws4 ws4Var = new ws4(this) {
            public final ex5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                ex5 ex5Var = this.b;
                switch (b) {
                    case 0:
                        ky2 ky2Var = (ky2) obj;
                        ky2Var.getClass();
                        String b2 = hc9.a(ex5.class).b();
                        Log.w(b2, "CorruptionException in " + ex5Var.a + " DataStore running in process " + Process.myPid(), ky2Var);
                        return new dm7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ex5Var.a;
                        LinkedHashSet linkedHashSet = jna.a;
                        linkedHashSet.getClass();
                        return dm2.a(new hna(context2, str2, kna.a, new i83(linkedHashSet, null, (byte) 3), new vjb(3, null)));
                }
            }
        };
        cd3 cd3Var = op3.a;
        cc3 cc3Var = cc3.c;
        kx5 kx5Var = new kx5();
        cc3Var.getClass();
        ix2 a = yie.a(cie.c(cc3Var, kx5Var));
        o46 o46Var = new o46(str, eb9Var, ws4Var, a);
        d[0].getClass();
        in8 in8Var2 = (in8) o46Var.c;
        if (in8Var2 == null) {
            synchronized (o46Var.b) {
                if (((in8) o46Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    jn8 jn8Var = new jn8((byte) 0, applicationContext, o46Var);
                    o46Var.c = new in8(new in8(new a93(new de4(jnf.d, be4.c, new ce4(jn8Var, (byte) 2)), dm2.a(new ki1((List) ws4Var.invoke(applicationContext), null, (byte) 3)), eb9Var, a)));
                }
                in8Var = (in8) o46Var.c;
                in8Var.getClass();
            }
            in8Var2 = in8Var;
        }
        this.c = in8Var2;
    }

    public final void a(ws4 ws4Var) {
        dm7 dm7Var = (dm7) bzd.a(new ki1(this, ws4Var, null, (byte) 6));
    }

    public final Object b(kn8 kn8Var, Long l) {
        kn8Var.getClass();
        return bzd.a(new cx5(this, kn8Var, l, null, (byte) 0));
    }
}
