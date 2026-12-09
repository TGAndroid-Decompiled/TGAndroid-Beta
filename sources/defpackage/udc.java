package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class udc {
    public static volatile d83 e;
    public final nl2 a;
    public final nl2 b;
    public final bf3 c;
    public final jb0 d;

    public udc(nl2 nl2Var, nl2 nl2Var2, bf3 bf3Var, jb0 jb0Var, t7d t7dVar) {
        this.a = nl2Var;
        this.b = nl2Var2;
        this.c = bf3Var;
        this.d = jb0Var;
        ((Executor) t7dVar.a).execute(new e2d(t7dVar, (byte) 15));
    }

    public static udc a() {
        d83 d83Var = e;
        if (d83Var != null) {
            return (udc) d83Var.f.mo9get();
        }
        bqb.d("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (udc.class) {
                if (e == null) {
                    xu9 xu9Var = new xu9((byte) 20, false);
                    context.getClass();
                    xu9Var.b = context;
                    e = xu9Var.E();
                }
            }
        }
    }

    public final sdc c(z61 z61Var) {
        Set singleton;
        byte[] bytes;
        if (js8.A(z61Var)) {
            singleton = DesugarCollections.unmodifiableSet(z61.d);
        } else {
            singleton = Collections.singleton(new z54("proto"));
        }
        j37 a = bc0.a();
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
            bytes = bh4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new sdc(singleton, a.q(), this);
    }
}
