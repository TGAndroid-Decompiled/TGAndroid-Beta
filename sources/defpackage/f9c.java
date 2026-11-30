package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class f9c {
    public static volatile g63 e;
    public final yj2 a;
    public final yj2 b;
    public final dd3 c;
    public final ba0 d;

    public f9c(yj2 yj2Var, yj2 yj2Var2, dd3 dd3Var, ba0 ba0Var, nca ncaVar) {
        this.a = yj2Var;
        this.b = yj2Var2;
        this.c = dd3Var;
        this.d = ba0Var;
        ((Executor) ncaVar.a).execute(new s7d(ncaVar, (byte) 1));
    }

    public static f9c a() {
        g63 g63Var = e;
        if (g63Var != null) {
            return (f9c) g63Var.f.mo8get();
        }
        llb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (f9c.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.b();
                }
            }
        }
    }

    public final d9c c(r51 r51Var) {
        Set singleton;
        byte[] bytes;
        if (tn8.A(r51Var)) {
            singleton = DesugarCollections.unmodifiableSet(r51.d);
        } else {
            singleton = Collections.singleton(new z34("proto"));
        }
        wz6 a = ta0.a();
        r51Var.getClass();
        a.b = "cct";
        String str = r51Var.a;
        String str2 = r51Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = se4.r("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new d9c(singleton, a.u(), this);
    }
}
