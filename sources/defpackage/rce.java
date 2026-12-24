package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class rce implements qfe {
    public static final Object d = new Object();
    public static final of6 e = new of6(jhe.class, (byte) 3);
    public static final boolean f;
    public static final fuf h;
    public volatile Object a;
    public volatile dce b;
    public volatile lce c;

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
            of6 of6Var = e;
            Logger c = of6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            of6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(lce lceVar) {
        lceVar.a = null;
        while (true) {
            lce lceVar2 = this.c;
            if (lceVar2 != lce.c) {
                lce lceVar3 = null;
                while (lceVar2 != null) {
                    lce lceVar4 = lceVar2.b;
                    if (lceVar2.a != null) {
                        lceVar3 = lceVar2;
                    } else if (lceVar3 != null) {
                        lceVar3.b = lceVar4;
                        if (lceVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, lceVar2, lceVar4)) {
                    }
                    lceVar2 = lceVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
