package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class szd implements q2e {
    public static final Object d = new Object();
    public static final y86 e = new y86(k4e.class, (byte) 3);
    public static final boolean f;
    public static final ygf h;
    public volatile Object a;
    public volatile ezd b;
    public volatile mzd c;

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
            y86 y86Var = e;
            Logger c = y86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            y86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(mzd mzdVar) {
        mzdVar.a = null;
        while (true) {
            mzd mzdVar2 = this.c;
            if (mzdVar2 != mzd.c) {
                mzd mzdVar3 = null;
                while (mzdVar2 != null) {
                    mzd mzdVar4 = mzdVar2.b;
                    if (mzdVar2.a != null) {
                        mzdVar3 = mzdVar2;
                    } else if (mzdVar3 != null) {
                        mzdVar3.b = mzdVar4;
                        if (mzdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, mzdVar2, mzdVar4)) {
                    }
                    mzdVar2 = mzdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
