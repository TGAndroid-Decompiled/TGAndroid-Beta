package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class nac {
    public static volatile a73 e;
    public final rk2 a;
    public final rk2 b;
    public final xd3 c;
    public final la0 d;

    public nac(rk2 rk2Var, rk2 rk2Var2, xd3 xd3Var, la0 la0Var, sda sdaVar) {
        this.a = rk2Var;
        this.b = rk2Var2;
        this.c = xd3Var;
        this.d = la0Var;
        ((Executor) sdaVar.a).execute(new g4d(sdaVar, (byte) 5));
    }

    public static nac a() {
        a73 a73Var = e;
        if (a73Var != null) {
            return (nac) a73Var.f.mo14get();
        }
        rmb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (nac.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.a();
                }
            }
        }
    }

    public final lac c(c61 c61Var) {
        Set singleton;
        byte[] bytes;
        if (zo8.A(c61Var)) {
            singleton = DesugarCollections.unmodifiableSet(c61.d);
        } else {
            singleton = Collections.singleton(new v44("proto"));
        }
        u07 a = db0.a();
        c61Var.getClass();
        a.b = "cct";
        String str = c61Var.a;
        String str2 = c61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = nf4.r("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new lac(singleton, a.v(), this);
    }
}
