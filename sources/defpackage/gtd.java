package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class gtd implements ewd {
    public static final Object d = new Object();
    public static final o46 e = new o46(zxd.class, (byte) 3);
    public static final boolean f;
    public static final gaf h;
    public volatile Object a;
    public volatile ssd b;
    public volatile atd c;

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
            o46 o46Var = e;
            Logger c = o46Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            o46Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(atd atdVar) {
        atdVar.a = null;
        while (true) {
            atd atdVar2 = this.c;
            if (atdVar2 != atd.c) {
                atd atdVar3 = null;
                while (atdVar2 != null) {
                    atd atdVar4 = atdVar2.b;
                    if (atdVar2.a != null) {
                        atdVar3 = atdVar2;
                    } else if (atdVar3 != null) {
                        atdVar3.b = atdVar4;
                        if (atdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, atdVar2, atdVar4)) {
                    }
                    atdVar2 = atdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
