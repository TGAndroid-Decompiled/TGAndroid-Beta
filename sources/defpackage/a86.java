package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class a86 {
    public static final ea6[] d;
    public final String a;
    public final ThreadLocal b;
    public final zz8 c;

    static {
        ad9 ad9Var = new ad9(uc1.NO_RECEIVER, a86.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ip9.a.getClass();
        d = new ea6[]{ad9Var};
    }

    public a86(Context context, String str) {
        zz8 zz8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        ef9 ef9Var = new ef9(new a15(this) {
            public final a86 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                a86 a86Var = this.b;
                switch (b) {
                    case 0:
                        v23 v23Var = (v23) obj;
                        v23Var.getClass();
                        String b2 = ip9.a(a86.class).b();
                        Log.w(b2, "CorruptionException in " + a86Var.a + " DataStore running in process " + Process.myPid(), v23Var);
                        return new cx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = a86Var.a;
                        LinkedHashSet linkedHashSet = k1b.a;
                        linkedHashSet.getClass();
                        return iq2.a(new i1b(context2, str2, l1b.a, new zc3(linkedHashSet, null, (byte) 3), new bzb(3, null)));
                }
            }
        }, (byte) 4);
        a15 a15Var = new a15(this) {
            public final a86 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                a86 a86Var = this.b;
                switch (b) {
                    case 0:
                        v23 v23Var = (v23) obj;
                        v23Var.getClass();
                        String b2 = ip9.a(a86.class).b();
                        Log.w(b2, "CorruptionException in " + a86Var.a + " DataStore running in process " + Process.myPid(), v23Var);
                        return new cx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = a86Var.a;
                        LinkedHashSet linkedHashSet = k1b.a;
                        linkedHashSet.getClass();
                        return iq2.a(new i1b(context2, str2, l1b.a, new zc3(linkedHashSet, null, (byte) 3), new bzb(3, null)));
                }
            }
        };
        ki3 ki3Var = vv3.a;
        ih3 ih3Var = ih3.c;
        g86 g86Var = new g86();
        ih3Var.getClass();
        t13 a = q2f.a(q1f.c(ih3Var, g86Var));
        lf6 lf6Var = new lf6(str, ef9Var, a15Var, a);
        d[0].getClass();
        zz8 zz8Var2 = (zz8) lf6Var.c;
        if (zz8Var2 == null) {
            synchronized (lf6Var.b) {
                if (((zz8) lf6Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    a09 a09Var = new a09((byte) 0, applicationContext, lf6Var);
                    lf6Var.c = new zz8(new zz8(new rd3(new tl4(f6g.d, rl4.c, new sl4(a09Var, (byte) 2)), iq2.a(new ll1((List) a15Var.invoke(applicationContext), null, (byte) 3)), ef9Var, a)));
                }
                zz8Var = (zz8) lf6Var.c;
                zz8Var.getClass();
            }
            zz8Var2 = zz8Var;
        }
        this.c = zz8Var2;
    }

    public final void a(a15 a15Var) {
        cx7 cx7Var = (cx7) she.a(new ll1(this, a15Var, null, (byte) 6));
    }

    public final Object b(b09 b09Var, Long l) {
        b09Var.getClass();
        return she.a(new y76(this, b09Var, l, null, (byte) 0));
    }
}
