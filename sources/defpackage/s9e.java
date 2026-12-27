package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class s9e {
    public static volatile ra3 e;
    public final xn2 a;
    public final xn2 b;
    public final ei3 c;
    public final tc0 d;

    public s9e(xn2 xn2Var, xn2 xn2Var2, ei3 ei3Var, tc0 tc0Var, ira iraVar) {
        this.a = xn2Var;
        this.b = xn2Var2;
        this.c = ei3Var;
        this.d = tc0Var;
        ((Executor) iraVar.b).execute(new t7f(iraVar, (byte) 3));
    }

    public static s9e a() {
        ra3 ra3Var = e;
        if (ra3Var != null) {
            return (s9e) ra3Var.f.mo11get();
        }
        dld.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (s9e.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.a();
                }
            }
        }
    }

    public final q9e c(n81 n81Var) {
        Set singleton;
        byte[] bytes;
        if (g19.B(n81Var)) {
            singleton = DesugarCollections.unmodifiableSet(n81.d);
        } else {
            singleton = Collections.singleton(new la4("proto"));
        }
        ta7 a = ld0.a();
        n81Var.getClass();
        a.b = "cct";
        String str = n81Var.a;
        String str2 = n81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = qz6.o("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new q9e(singleton, a.q(), this);
    }
}
