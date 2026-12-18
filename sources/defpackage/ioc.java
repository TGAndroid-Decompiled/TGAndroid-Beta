package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class ioc {
    public static volatile v93 e;
    public final cn2 a;
    public final cn2 b;
    public final jh3 c;
    public final vb0 d;

    public ioc(cn2 cn2Var, cn2 cn2Var2, jh3 jh3Var, vb0 vb0Var, zjd zjdVar) {
        this.a = cn2Var;
        this.b = cn2Var2;
        this.c = jh3Var;
        this.d = vb0Var;
        ((Executor) zjdVar.b).execute(new m6d(zjdVar, (byte) 29));
    }

    public static ioc a() {
        v93 v93Var = e;
        if (v93Var != null) {
            return (ioc) v93Var.f.mo4get();
        }
        wzb.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (ioc.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.a();
                }
            }
        }
    }

    public final goc c(t71 t71Var) {
        Set singleton;
        byte[] bytes;
        if (wz8.B(t71Var)) {
            singleton = DesugarCollections.unmodifiableSet(t71.d);
        } else {
            singleton = Collections.singleton(new k94("proto"));
        }
        p97 a = nc0.a();
        t71Var.getClass();
        a.b = "cct";
        String str = t71Var.a;
        String str2 = t71Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ny6.n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new goc(singleton, a.n(), this);
    }
}
