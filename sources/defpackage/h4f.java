package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class h4f {
    public static volatile v73 e;
    public final jl2 a;
    public final jl2 b;
    public final lf3 c;
    public final dc0 d;

    public h4f(jl2 jl2Var, jl2 jl2Var2, lf3 lf3Var, dc0 dc0Var, zzf zzfVar) {
        this.a = jl2Var;
        this.b = jl2Var2;
        this.c = lf3Var;
        this.d = dc0Var;
        ((Executor) zzfVar.b).execute(new wvf(zzfVar, (byte) 14));
    }

    public static h4f a() {
        v73 v73Var = e;
        if (v73Var != null) {
            return (h4f) v73Var.f.mo6get();
        }
        rfe.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (h4f.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.c();
                }
            }
        }
    }

    public final f4f c(k71 k71Var) {
        Set singleton;
        byte[] bytes;
        if (nu8.B(k71Var)) {
            singleton = DesugarCollections.unmodifiableSet(k71.d);
        } else {
            singleton = Collections.singleton(new w64("proto"));
        }
        d57 a = vc0.a();
        k71Var.getClass();
        a.b = "cct";
        String str = k71Var.a;
        String str2 = k71Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = zt6.p("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new f4f(singleton, a.u(), this);
    }
}
