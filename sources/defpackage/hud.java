package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class hud implements exd {
    public static final Object d = new Object();
    public static final l56 e = new l56(yyd.class, (byte) 3);
    public static final boolean f;
    public static final hbf h;
    public volatile Object a;
    public volatile ttd b;
    public volatile bud c;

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
            l56 l56Var = e;
            Logger c = l56Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            l56Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(bud budVar) {
        budVar.a = null;
        while (true) {
            bud budVar2 = this.c;
            if (budVar2 != bud.c) {
                bud budVar3 = null;
                while (budVar2 != null) {
                    bud budVar4 = budVar2.b;
                    if (budVar2.a != null) {
                        budVar3 = budVar2;
                    } else if (budVar3 != null) {
                        budVar3.b = budVar4;
                        if (budVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, budVar2, budVar4)) {
                    }
                    budVar2 = budVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
