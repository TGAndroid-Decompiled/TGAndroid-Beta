package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class p0f {
    public static volatile u73 e;
    public final il2 a;
    public final il2 b;
    public final kf3 c;
    public final dc0 d;

    public p0f(il2 il2Var, il2 il2Var2, kf3 kf3Var, dc0 dc0Var, ewf ewfVar) {
        this.a = il2Var;
        this.b = il2Var2;
        this.c = kf3Var;
        this.d = dc0Var;
        ((Executor) ewfVar.b).execute(new uvf(ewfVar, (byte) 6));
    }

    public static p0f a() {
        u73 u73Var = e;
        if (u73Var != null) {
            return (p0f) u73Var.f.mo6get();
        }
        vce.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (p0f.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.c();
                }
            }
        }
    }

    public final n0f c(j71 j71Var) {
        Set singleton;
        byte[] bytes;
        if (vs8.B(j71Var)) {
            singleton = DesugarCollections.unmodifiableSet(j71.d);
        } else {
            singleton = Collections.singleton(new v64("proto"));
        }
        w37 a = vc0.a();
        j71Var.getClass();
        a.b = "cct";
        String str = j71Var.a;
        String str2 = j71Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ss6.p("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new n0f(singleton, a.u(), this);
    }
}
