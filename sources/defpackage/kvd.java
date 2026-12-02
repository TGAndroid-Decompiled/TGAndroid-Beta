package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class kvd implements iyd {
    public static final Object d = new Object();
    public static final g66 e = new g66(c0e.class, (byte) 3);
    public static final boolean f;
    public static final lcf h;
    public volatile Object a;
    public volatile wud b;
    public volatile evd c;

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
            g66 g66Var = e;
            Logger c = g66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            g66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(evd evdVar) {
        evdVar.a = null;
        while (true) {
            evd evdVar2 = this.c;
            if (evdVar2 != evd.c) {
                evd evdVar3 = null;
                while (evdVar2 != null) {
                    evd evdVar4 = evdVar2.b;
                    if (evdVar2.a != null) {
                        evdVar3 = evdVar2;
                    } else if (evdVar3 != null) {
                        evdVar3.b = evdVar4;
                        if (evdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, evdVar2, evdVar4)) {
                    }
                    evdVar2 = evdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
