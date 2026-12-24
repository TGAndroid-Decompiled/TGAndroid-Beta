package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class g3e implements d6e {
    public static final Object d = new Object();
    public static final n96 e = new n96(w7e.class, (byte) 3);
    public static final boolean f;
    public static final jkf h;
    public volatile Object a;
    public volatile s2e b;
    public volatile a3e c;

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
            n96 n96Var = e;
            Logger c = n96Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            n96Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(a3e a3eVar) {
        a3eVar.a = null;
        while (true) {
            a3e a3eVar2 = this.c;
            if (a3eVar2 != a3e.c) {
                a3e a3eVar3 = null;
                while (a3eVar2 != null) {
                    a3e a3eVar4 = a3eVar2.b;
                    if (a3eVar2.a != null) {
                        a3eVar3 = a3eVar2;
                    } else if (a3eVar3 != null) {
                        a3eVar3.b = a3eVar4;
                        if (a3eVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, a3eVar2, a3eVar4)) {
                    }
                    a3eVar2 = a3eVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
