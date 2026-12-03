package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class gbc {
    public static volatile u73 e;
    public final fl2 a;
    public final fl2 b;
    public final re3 c;
    public final za0 d;

    public gbc(fl2 fl2Var, fl2 fl2Var2, re3 re3Var, za0 za0Var, hea heaVar) {
        this.a = fl2Var;
        this.b = fl2Var2;
        this.c = re3Var;
        this.d = za0Var;
        ((Executor) heaVar.a).execute(new y6d(heaVar, (byte) 4));
    }

    public static gbc a() {
        u73 u73Var = e;
        if (u73Var != null) {
            return (gbc) u73Var.f.mo11get();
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

    public final ebc c(p61 p61Var) {
        Set singleton;
        byte[] bytes;
        if (op8.A(p61Var)) {
            singleton = DesugarCollections.unmodifiableSet(p61.d);
        } else {
            singleton = Collections.singleton(new r54("proto"));
        }
        p17 a = rb0.a();
        p61Var.getClass();
        a.b = "cct";
        String str = p61Var.a;
        String str2 = p61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = en4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ebc(singleton, a.v(), this);
    }
}
