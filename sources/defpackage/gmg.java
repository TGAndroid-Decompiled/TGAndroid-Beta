package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class gmg implements dpg {
    public static final Object d = new Object();
    public static final e96 e = new e96(wqg.class, (byte) 3);
    public static final boolean f;
    public static final i4i h;
    public volatile Object a;
    public volatile slg b;
    public volatile amg c;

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
            e96 e96Var = e;
            Logger c = e96Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            e96Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(amg amgVar) {
        amgVar.a = null;
        while (true) {
            amg amgVar2 = this.c;
            if (amgVar2 != amg.c) {
                amg amgVar3 = null;
                while (amgVar2 != null) {
                    amg amgVar4 = amgVar2.b;
                    if (amgVar2.a != null) {
                        amgVar3 = amgVar2;
                    } else if (amgVar3 != null) {
                        amgVar3.b = amgVar4;
                        if (amgVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, amgVar2, amgVar4)) {
                    }
                    amgVar2 = amgVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
