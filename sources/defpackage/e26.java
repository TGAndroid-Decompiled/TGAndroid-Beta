package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class e26 {
    public static final d46[] d;
    public final String a;
    public final ThreadLocal b;
    public final cu8 c;

    static {
        r69 r69Var = new r69(jb1.NO_RECEIVER, e26.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        pi9.a.getClass();
        d = new d46[]{r69Var};
    }

    public e26(Context context, String str) {
        cu8 cu8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        xa8 xa8Var = new xa8(new xw4(this) {
            public final e26 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                e26 e26Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = pi9.a(e26.class).b();
                        Log.w(b2, "CorruptionException in " + e26Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new nr7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = e26Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return on2.a(new vsa(context2, str2, ysa.a, new x93(linkedHashSet, null, (byte) 3), new lqb(3, null)));
                }
            }
        }, (byte) 13);
        xw4 xw4Var = new xw4(this) {
            public final e26 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                e26 e26Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = pi9.a(e26.class).b();
                        Log.w(b2, "CorruptionException in " + e26Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new nr7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = e26Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return on2.a(new vsa(context2, str2, ysa.a, new x93(linkedHashSet, null, (byte) 3), new lqb(3, null)));
                }
            }
        };
        kf3 kf3Var = rs3.a;
        ie3 ie3Var = ie3.c;
        k26 k26Var = new k26();
        ie3Var.getClass();
        uy2 a = pih.a(ghh.c(ie3Var, k26Var));
        i96 i96Var = new i96(str, xa8Var, xw4Var, a);
        d[0].getClass();
        cu8 cu8Var2 = (cu8) i96Var.c;
        if (cu8Var2 == null) {
            synchronized (i96Var.b) {
                if (((cu8) i96Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    du8 du8Var = new du8((byte) 0, applicationContext, i96Var);
                    i96Var.c = new cu8(new cu8(new pa3(new wh4(wki.d, uh4.c, new vh4(du8Var, (byte) 2)), on2.a(new xj1((List) xw4Var.invoke(applicationContext), null, (byte) 3)), xa8Var, a)));
                }
                cu8Var = (cu8) i96Var.c;
                cu8Var.getClass();
            }
            cu8Var2 = cu8Var;
        }
        this.c = cu8Var2;
    }

    public final void a(xw4 xw4Var) {
        nr7 nr7Var = (nr7) rwg.a(new xj1(this, xw4Var, null, (byte) 6));
    }

    public final Object b(eu8 eu8Var, Long l) {
        eu8Var.getClass();
        return rwg.a(new c26(this, eu8Var, l, null, (byte) 0));
    }
}
