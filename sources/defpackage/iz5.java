package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class iz5 {
    public static final m16[] d;
    public final String a;
    public final ThreadLocal b;
    public final mq8 c;

    static {
        z29 z29Var = new z29(ta1.NO_RECEIVER, iz5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        hf9.a.getClass();
        d = new m16[]{z29Var};
    }

    public iz5(Context context, String str) {
        mq8 mq8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        e59 e59Var = new e59(new vu4(this) {
            public final iz5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                iz5 iz5Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = hf9.a(iz5.class).b();
                        Log.w(b2, "CorruptionException in " + iz5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new eo7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = iz5Var.a;
                        LinkedHashSet linkedHashSet = mqa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new kqa(context2, str2, nqa.a, new v93(linkedHashSet, null, (byte) 3), new hnb(3, null)));
                }
            }
        }, (byte) 4);
        vu4 vu4Var = new vu4(this) {
            public final iz5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                iz5 iz5Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = hf9.a(iz5.class).b();
                        Log.w(b2, "CorruptionException in " + iz5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new eo7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = iz5Var.a;
                        LinkedHashSet linkedHashSet = mqa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new kqa(context2, str2, nqa.a, new v93(linkedHashSet, null, (byte) 3), new hnb(3, null)));
                }
            }
        };
        pe3 pe3Var = dr3.a;
        pd3 pd3Var = pd3.c;
        oz5 oz5Var = new oz5();
        pd3Var.getClass();
        uy2 a = wme.a(yle.c(pd3Var, oz5Var));
        q66 q66Var = new q66(str, e59Var, vu4Var, a);
        d[0].getClass();
        mq8 mq8Var2 = (mq8) q66Var.c;
        if (mq8Var2 == null) {
            synchronized (q66Var.b) {
                if (((mq8) q66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    nq8 nq8Var = new nq8((byte) 0, applicationContext, q66Var);
                    q66Var.c = new mq8(new mq8(new na3(new eg4(arf.d, cg4.c, new dg4(nq8Var, (byte) 2)), kn2.a(new jj1((List) vu4Var.invoke(applicationContext), null, (byte) 3)), e59Var, a)));
                }
                mq8Var = (mq8) q66Var.c;
                mq8Var.getClass();
            }
            mq8Var2 = mq8Var;
        }
        this.c = mq8Var2;
    }

    public final void a(vu4 vu4Var) {
        eo7 eo7Var = (eo7) u2e.a(new jj1(this, vu4Var, null, (byte) 6));
    }

    public final Object b(oq8 oq8Var, Long l) {
        oq8Var.getClass();
        return u2e.a(new gz5(this, oq8Var, l, null, (byte) 0));
    }
}
