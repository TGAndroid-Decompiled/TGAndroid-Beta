package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class oqc {
    public static volatile za3 e;
    public final fo2 a;
    public final fo2 b;
    public final ni3 c;
    public final vc0 d;

    public oqc(fo2 fo2Var, fo2 fo2Var2, ni3 ni3Var, vc0 vc0Var, omd omdVar) {
        this.a = fo2Var;
        this.b = fo2Var2;
        this.c = ni3Var;
        this.d = vc0Var;
        ((Executor) omdVar.b).execute(new rod(omdVar, (byte) 2));
    }

    public static oqc a() {
        za3 za3Var = e;
        if (za3Var != null) {
            return (oqc) za3Var.f.mo24get();
        }
        w5c.h("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (oqc.class) {
                if (e == null) {
                    ?? obj = new Object();
                    context.getClass();
                    obj.a = context;
                    e = obj.a();
                }
            }
        }
    }

    public final mqc c(t81 t81Var) {
        Set singleton;
        byte[] bytes;
        if (j19.B(t81Var)) {
            singleton = DesugarCollections.unmodifiableSet(t81.d);
        } else {
            singleton = Collections.singleton(new ra4("proto"));
        }
        bb7 a = nd0.a();
        t81Var.getClass();
        a.b = "cct";
        String str = t81Var.a;
        String str2 = t81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = yz6.n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new mqc(singleton, a.o(), this);
    }
}
