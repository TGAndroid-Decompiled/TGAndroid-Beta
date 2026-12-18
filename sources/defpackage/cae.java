package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class cae implements zce {
    public static final Object d = new Object();
    public static final fe6 e = new fe6(tee.class, (byte) 3);
    public static final boolean f;
    public static final srf h;
    public volatile Object a;
    public volatile o9e b;
    public volatile w9e c;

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
            fe6 fe6Var = e;
            Logger c = fe6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            fe6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(w9e w9eVar) {
        w9eVar.a = null;
        while (true) {
            w9e w9eVar2 = this.c;
            if (w9eVar2 != w9e.c) {
                w9e w9eVar3 = null;
                while (w9eVar2 != null) {
                    w9e w9eVar4 = w9eVar2.b;
                    if (w9eVar2.a != null) {
                        w9eVar3 = w9eVar2;
                    } else if (w9eVar3 != null) {
                        w9eVar3.b = w9eVar4;
                        if (w9eVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, w9eVar2, w9eVar4)) {
                    }
                    w9eVar2 = w9eVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
