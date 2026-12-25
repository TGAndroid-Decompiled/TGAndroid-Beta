package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class jbe implements hee {
    public static final Object d = new Object();
    public static final lf6 e = new lf6(age.class, (byte) 3);
    public static final boolean f;
    public static final ysf h;
    public volatile Object a;
    public volatile vae b;
    public volatile dbe c;

    static {
        boolean z;
        Object obj;
        Throwable th;
        Throwable th2;
        ?? r0;
        Object obj2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property != null && !property.contains("Android")) {
            try {
                obj2 = new Object();
            } catch (NoClassDefFoundError unused2) {
                obj2 = new Object();
            }
        } else {
            try {
                obj2 = new Object();
            } catch (Error | Exception e2) {
                try {
                    obj = new Object();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    obj = new Object();
                }
                th = th3;
                th2 = e2;
                r0 = obj;
            }
        }
        th = null;
        th2 = null;
        r0 = obj2;
        h = r0;
        if (th != null) {
            lf6 lf6Var = e;
            Logger c = lf6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            lf6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(dbe dbeVar) {
        dbeVar.a = null;
        while (true) {
            dbe dbeVar2 = this.c;
            if (dbeVar2 != dbe.c) {
                dbe dbeVar3 = null;
                while (dbeVar2 != null) {
                    dbe dbeVar4 = dbeVar2.b;
                    if (dbeVar2.a != null) {
                        dbeVar3 = dbeVar2;
                    } else if (dbeVar3 != null) {
                        dbeVar3.b = dbeVar4;
                        if (dbeVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, dbeVar2, dbeVar4)) {
                    }
                    dbeVar2 = dbeVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
