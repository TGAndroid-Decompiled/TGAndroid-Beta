package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class pdc {
    public static volatile b83 e;
    public final nl2 a;
    public final nl2 b;
    public final ze3 c;
    public final jb0 d;

    public pdc(nl2 nl2Var, nl2 nl2Var2, ze3 ze3Var, jb0 jb0Var, k7d k7dVar) {
        this.a = nl2Var;
        this.b = nl2Var2;
        this.c = ze3Var;
        this.d = jb0Var;
        ((Executor) k7dVar.a).execute(new j2d(k7dVar, (byte) 13));
    }

    public static pdc a() {
        b83 b83Var = e;
        if (b83Var != null) {
            return (pdc) b83Var.f.mo8get();
        }
        xpb.d("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (pdc.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.B();
                }
            }
        }
    }

    public final mdc c(z61 z61Var) {
        Set singleton;
        byte[] bytes;
        if (zr8.A(z61Var)) {
            singleton = DesugarCollections.unmodifiableSet(z61.d);
        } else {
            singleton = Collections.singleton(new x54("proto"));
        }
        x27 a = bc0.a();
        z61Var.getClass();
        a.b = "cct";
        String str = z61Var.a;
        String str2 = z61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ah4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new mdc(singleton, a.u(), this);
    }
}
