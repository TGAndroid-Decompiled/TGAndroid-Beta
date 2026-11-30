package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class ord implements mud {
    public static final Object d = new Object();
    public static final l36 e = new l36(gwd.class, (byte) 3);
    public static final boolean f;
    public static final m8f h;
    public volatile Object a;
    public volatile ard b;
    public volatile ird c;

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
            l36 l36Var = e;
            Logger c = l36Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            l36Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(ird irdVar) {
        irdVar.a = null;
        while (true) {
            ird irdVar2 = this.c;
            if (irdVar2 != ird.c) {
                ird irdVar3 = null;
                while (irdVar2 != null) {
                    ird irdVar4 = irdVar2.b;
                    if (irdVar2.a != null) {
                        irdVar3 = irdVar2;
                    } else if (irdVar3 != null) {
                        irdVar3.b = irdVar4;
                        if (irdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, irdVar2, irdVar4)) {
                    }
                    irdVar2 = irdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
