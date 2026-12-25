package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class fpc {
    public static volatile xa3 e;
    public final do2 a;
    public final do2 b;
    public final li3 c;
    public final vc0 d;

    public fpc(do2 do2Var, do2 do2Var2, li3 li3Var, vc0 vc0Var, fld fldVar) {
        this.a = do2Var;
        this.b = do2Var2;
        this.c = li3Var;
        this.d = vc0Var;
        ((Executor) fldVar.b).execute(new hld(fldVar, (byte) 5));
    }

    public static fpc a() {
        xa3 xa3Var = e;
        if (xa3Var != null) {
            return (fpc) xa3Var.f.mo24get();
        }
        qac.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (fpc.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.a();
                }
            }
        }
    }

    public final dpc c(r81 r81Var) {
        Set singleton;
        byte[] bytes;
        if (k09.B(r81Var)) {
            singleton = DesugarCollections.unmodifiableSet(r81.d);
        } else {
            singleton = Collections.singleton(new pa4("proto"));
        }
        ma7 a = nd0.a();
        r81Var.getClass();
        a.b = "cct";
        String str = r81Var.a;
        String str2 = r81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = jz6.o("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new dpc(singleton, a.o(), this);
    }
}
