package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class exd implements b0e {
    public static final Object d = new Object();
    public static final v66 e = new v66(w1e.class, (byte) 3);
    public static final boolean f;
    public static final jef h;
    public volatile Object a;
    public volatile qwd b;
    public volatile ywd c;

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
            v66 v66Var = e;
            Logger c = v66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            v66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(ywd ywdVar) {
        ywdVar.a = null;
        while (true) {
            ywd ywdVar2 = this.c;
            if (ywdVar2 != ywd.c) {
                ywd ywdVar3 = null;
                while (ywdVar2 != null) {
                    ywd ywdVar4 = ywdVar2.b;
                    if (ywdVar2.a != null) {
                        ywdVar3 = ywdVar2;
                    } else if (ywdVar3 != null) {
                        ywdVar3.b = ywdVar4;
                        if (ywdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, ywdVar2, ywdVar4)) {
                    }
                    ywdVar2 = ywdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
