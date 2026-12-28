package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class d26 {
    public static final c46[] d;
    public final String a;
    public final ThreadLocal b;
    public final ks8 c;

    static {
        z49 z49Var = new z49(ib1.NO_RECEIVER, d26.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        xg9.a.getClass();
        d = new c46[]{z49Var};
    }

    public d26(Context context, String str) {
        ks8 ks8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        f98 f98Var = new f98(new ww4(this) {
            public final d26 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                d26 d26Var = this.b;
                switch (b) {
                    case 0:
                        uz2 uz2Var = (uz2) obj;
                        uz2Var.getClass();
                        String b2 = xg9.a(d26.class).b();
                        Log.w(b2, "CorruptionException in " + d26Var.a + " DataStore running in process " + Process.myPid(), uz2Var);
                        return new iq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = d26Var.a;
                        LinkedHashSet linkedHashSet = era.a;
                        linkedHashSet.getClass();
                        return nn2.a(new cra(context2, str2, fra.a, new w93(linkedHashSet, null, (byte) 3), new dob(3, null)));
                }
            }
        }, (byte) 13);
        ww4 ww4Var = new ww4(this) {
            public final d26 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                d26 d26Var = this.b;
                switch (b) {
                    case 0:
                        uz2 uz2Var = (uz2) obj;
                        uz2Var.getClass();
                        String b2 = xg9.a(d26.class).b();
                        Log.w(b2, "CorruptionException in " + d26Var.a + " DataStore running in process " + Process.myPid(), uz2Var);
                        return new iq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = d26Var.a;
                        LinkedHashSet linkedHashSet = era.a;
                        linkedHashSet.getClass();
                        return nn2.a(new cra(context2, str2, fra.a, new w93(linkedHashSet, null, (byte) 3), new dob(3, null)));
                }
            }
        };
        jf3 jf3Var = qs3.a;
        he3 he3Var = he3.c;
        j26 j26Var = new j26();
        he3Var.getClass();
        sy2 a = bfh.a(wdh.c(he3Var, j26Var));
        e96 e96Var = new e96(str, f98Var, ww4Var, a);
        d[0].getClass();
        ks8 ks8Var2 = (ks8) e96Var.c;
        if (ks8Var2 == null) {
            synchronized (e96Var.b) {
                if (((ks8) e96Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    ls8 ls8Var = new ls8((byte) 0, applicationContext, e96Var);
                    e96Var.c = new ks8(new ks8(new oa3(new vh4(chi.d, th4.c, new uh4(ls8Var, (byte) 2)), nn2.a(new wj1((List) ww4Var.invoke(applicationContext), null, (byte) 3)), f98Var, a)));
                }
                ks8Var = (ks8) e96Var.c;
                ks8Var.getClass();
            }
            ks8Var2 = ks8Var;
        }
        this.c = ks8Var2;
    }

    public final void a(ww4 ww4Var) {
        iq7 iq7Var = (iq7) zsg.a(new wj1(this, ww4Var, null, (byte) 6));
    }

    public final Object b(ms8 ms8Var, Long l) {
        ms8Var.getClass();
        return zsg.a(new b26(this, ms8Var, l, null, (byte) 0));
    }
}
