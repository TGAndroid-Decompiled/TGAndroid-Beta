package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class oxg implements l0h {
    public static final Object d = new Object();
    public static final x56 e = new x56(f2h.class, (byte) 3);
    public static final boolean f;
    public static final uhi h;
    public volatile Object a;
    public volatile axg b;
    public volatile ixg c;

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
            x56 x56Var = e;
            Logger c = x56Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            x56Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(ixg ixgVar) {
        ixgVar.a = null;
        while (true) {
            ixg ixgVar2 = this.c;
            if (ixgVar2 != ixg.c) {
                ixg ixgVar3 = null;
                while (ixgVar2 != null) {
                    ixg ixgVar4 = ixgVar2.b;
                    if (ixgVar2.a != null) {
                        ixgVar3 = ixgVar2;
                    } else if (ixgVar3 != null) {
                        ixgVar3.b = ixgVar4;
                        if (ixgVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, ixgVar2, ixgVar4)) {
                    }
                    ixgVar2 = ixgVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
