package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class aqg implements xsg {
    public static final Object d = new Object();
    public static final i96 e = new i96(rug.class, (byte) 3);
    public static final boolean f;
    public static final a8i h;
    public volatile Object a;
    public volatile mpg b;
    public volatile upg c;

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
            i96 i96Var = e;
            Logger c = i96Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            i96Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(upg upgVar) {
        upgVar.a = null;
        while (true) {
            upg upgVar2 = this.c;
            if (upgVar2 != upg.c) {
                upg upgVar3 = null;
                while (upgVar2 != null) {
                    upg upgVar4 = upgVar2.b;
                    if (upgVar2.a != null) {
                        upgVar3 = upgVar2;
                    } else if (upgVar3 != null) {
                        upgVar3.b = upgVar4;
                        if (upgVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, upgVar2, upgVar4)) {
                    }
                    upgVar2 = upgVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
