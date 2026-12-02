package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class gbc {
    public static volatile t73 e;
    public final el2 a;
    public final el2 b;
    public final qe3 c;
    public final ya0 d;

    public gbc(el2 el2Var, el2 el2Var2, qe3 qe3Var, ya0 ya0Var, hea heaVar) {
        this.a = el2Var;
        this.b = el2Var2;
        this.c = qe3Var;
        this.d = ya0Var;
        ((Executor) heaVar.a).execute(new a7d(heaVar, (byte) 3));
    }

    public static gbc a() {
        t73 t73Var = e;
        if (t73Var != null) {
            return (gbc) t73Var.f.mo11get();
        }
        knb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (gbc.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.a();
                }
            }
        }
    }

    public final ebc c(o61 o61Var) {
        Set singleton;
        byte[] bytes;
        if (op8.A(o61Var)) {
            singleton = DesugarCollections.unmodifiableSet(o61.d);
        } else {
            singleton = Collections.singleton(new q54("proto"));
        }
        o17 a = qb0.a();
        o61Var.getClass();
        a.b = "cct";
        String str = o61Var.a;
        String str2 = o61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = jg4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ebc(singleton, a.v(), this);
    }
}
