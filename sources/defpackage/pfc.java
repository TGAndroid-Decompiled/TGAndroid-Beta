package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class pfc {
    public static volatile p83 e;
    public final zl2 a;
    public final zl2 b;
    public final nf3 c;
    public final kb0 d;

    public pfc(zl2 zl2Var, zl2 zl2Var2, nf3 nf3Var, kb0 kb0Var, o9d o9dVar) {
        this.a = zl2Var;
        this.b = zl2Var2;
        this.c = nf3Var;
        this.d = kb0Var;
        ((Executor) o9dVar.a).execute(new z2d(o9dVar, (byte) 16));
    }

    public static pfc a() {
        p83 p83Var = e;
        if (p83Var != null) {
            return (pfc) p83Var.f.mo22get();
        }
        prb.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (pfc.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.b();
                }
            }
        }
    }

    public final mfc c(c71 c71Var) {
        Set singleton;
        byte[] bytes;
        if (ct8.B(c71Var)) {
            singleton = DesugarCollections.unmodifiableSet(c71.d);
        } else {
            singleton = Collections.singleton(new n64("proto"));
        }
        v37 a = cc0.a();
        c71Var.getClass();
        a.b = "cct";
        String str = c71Var.a;
        String str2 = c71Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = io4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new mfc(singleton, a.r(), this);
    }
}
