package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class kud implements hxd {
    public static final Object d = new Object();
    public static final m56 e = new m56(bzd.class, (byte) 3);
    public static final boolean f;
    public static final kbf h;
    public volatile Object a;
    public volatile wtd b;
    public volatile eud c;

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
            m56 m56Var = e;
            Logger c = m56Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            m56Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(eud eudVar) {
        eudVar.a = null;
        while (true) {
            eud eudVar2 = this.c;
            if (eudVar2 != eud.c) {
                eud eudVar3 = null;
                while (eudVar2 != null) {
                    eud eudVar4 = eudVar2.b;
                    if (eudVar2.a != null) {
                        eudVar3 = eudVar2;
                    } else if (eudVar3 != null) {
                        eudVar3.b = eudVar4;
                        if (eudVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, eudVar2, eudVar4)) {
                    }
                    eudVar2 = eudVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
