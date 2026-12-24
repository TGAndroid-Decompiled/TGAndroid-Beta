package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class d86 {
    public static final ha6[] d;
    public final String a;
    public final ThreadLocal b;
    public final y09 c;

    static {
        ae9 ae9Var = new ae9(wc1.NO_RECEIVER, d86.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        iq9.a.getClass();
        d = new ha6[]{ae9Var};
    }

    public d86(Context context, String str) {
        y09 y09Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        eg9 eg9Var = new eg9(new c15(this) {
            public final d86 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                d86 d86Var = this.b;
                switch (b) {
                    case 0:
                        x23 x23Var = (x23) obj;
                        x23Var.getClass();
                        String b2 = iq9.a(d86.class).b();
                        Log.w(b2, "CorruptionException in " + d86Var.a + " DataStore running in process " + Process.myPid(), x23Var);
                        return new qx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = d86Var.a;
                        LinkedHashSet linkedHashSet = k2b.a;
                        linkedHashSet.getClass();
                        return kq2.a(new i2b(context2, str2, l2b.a, new bd3(linkedHashSet, null, (byte) 3), new i0c(3, null)));
                }
            }
        }, (byte) 4);
        c15 c15Var = new c15(this) {
            public final d86 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                d86 d86Var = this.b;
                switch (b) {
                    case 0:
                        x23 x23Var = (x23) obj;
                        x23Var.getClass();
                        String b2 = iq9.a(d86.class).b();
                        Log.w(b2, "CorruptionException in " + d86Var.a + " DataStore running in process " + Process.myPid(), x23Var);
                        return new qx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = d86Var.a;
                        LinkedHashSet linkedHashSet = k2b.a;
                        linkedHashSet.getClass();
                        return kq2.a(new i2b(context2, str2, l2b.a, new bd3(linkedHashSet, null, (byte) 3), new i0c(3, null)));
                }
            }
        };
        mi3 mi3Var = xv3.a;
        kh3 kh3Var = kh3.c;
        j86 j86Var = new j86();
        kh3Var.getClass();
        v13 a = v3f.a(t2f.c(kh3Var, j86Var));
        of6 of6Var = new of6(str, eg9Var, c15Var, a);
        d[0].getClass();
        y09 y09Var2 = (y09) of6Var.c;
        if (y09Var2 == null) {
            synchronized (of6Var.b) {
                if (((y09) of6Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    z09 z09Var = new z09((byte) 0, applicationContext, of6Var);
                    of6Var.c = new y09(new y09(new td3(new vl4(o7g.d, tl4.c, new ul4(z09Var, (byte) 2)), kq2.a(new nl1((List) c15Var.invoke(applicationContext), null, (byte) 3)), eg9Var, a)));
                }
                y09Var = (y09) of6Var.c;
                y09Var.getClass();
            }
            y09Var2 = y09Var;
        }
        this.c = y09Var2;
    }

    public final void a(c15 c15Var) {
        qx7 qx7Var = (qx7) yie.a(new nl1(this, c15Var, null, (byte) 6));
    }

    public final Object b(a19 a19Var, Long l) {
        a19Var.getClass();
        return yie.a(new b86(this, a19Var, l, null, (byte) 0));
    }
}
