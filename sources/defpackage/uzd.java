package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class uzd implements s2e {
    public static final Object d = new Object();
    public static final z86 e = new z86(m4e.class, (byte) 3);
    public static final boolean f;
    public static final ahf h;
    public volatile Object a;
    public volatile gzd b;
    public volatile ozd c;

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
            z86 z86Var = e;
            Logger c = z86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            z86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(ozd ozdVar) {
        ozdVar.a = null;
        while (true) {
            ozd ozdVar2 = this.c;
            if (ozdVar2 != ozd.c) {
                ozd ozdVar3 = null;
                while (ozdVar2 != null) {
                    ozd ozdVar4 = ozdVar2.b;
                    if (ozdVar2.a != null) {
                        ozdVar3 = ozdVar2;
                    } else if (ozdVar3 != null) {
                        ozdVar3.b = ozdVar4;
                        if (ozdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, ozdVar2, ozdVar4)) {
                    }
                    ozdVar2 = ozdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
