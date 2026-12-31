package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class u2 implements ib6 {
    public static final Object d = new Object();
    public static final x56 e = new x56(o2.class, (byte) 0);
    public static final boolean f;
    public static final bzg h;
    public volatile Object a;
    public volatile l2 b;
    public volatile t2 c;

    static {
        Object obj;
        Throwable th;
        ?? r0;
        Object obj2;
        boolean z = false;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e2 = null;
        if (property != null && !property.contains("Android")) {
            try {
                obj2 = new Object();
            } catch (NoClassDefFoundError unused2) {
                obj2 = new Object();
            }
        } else {
            try {
                obj2 = new Object();
            } catch (Error | Exception e3) {
                try {
                    obj = new Object();
                } catch (Error | Exception e4) {
                    e2 = e4;
                    obj = new Object();
                }
                Object obj3 = obj;
                th = e3;
                r0 = obj3;
            }
        }
        th = null;
        r0 = obj2;
        h = r0;
        if (e2 != null) {
            x56 x56Var = e;
            Logger a = x56Var.a();
            Level level = Level.SEVERE;
            a.log(level, "UnsafeAtomicHelper is broken!", th);
            x56Var.a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e2);
        }
    }

    public final void a(t2 t2Var) {
        t2Var.a = null;
        while (true) {
            t2 t2Var2 = this.c;
            if (t2Var2 != t2.c) {
                t2 t2Var3 = null;
                while (t2Var2 != null) {
                    t2 t2Var4 = t2Var2.b;
                    if (t2Var2.a != null) {
                        t2Var3 = t2Var2;
                    } else if (t2Var3 != null) {
                        t2Var3.b = t2Var4;
                        if (t2Var3.a == null) {
                            break;
                        }
                    } else if (h.c(this, t2Var2, t2Var4)) {
                    }
                    t2Var2 = t2Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
