package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class jvd implements hyd {
    public static final Object d = new Object();
    public static final f66 e = new f66(b0e.class, (byte) 3);
    public static final boolean f;
    public static final kcf h;
    public volatile Object a;
    public volatile vud b;
    public volatile dvd c;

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
            f66 f66Var = e;
            Logger c = f66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            f66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(dvd dvdVar) {
        dvdVar.a = null;
        while (true) {
            dvd dvdVar2 = this.c;
            if (dvdVar2 != dvd.c) {
                dvd dvdVar3 = null;
                while (dvdVar2 != null) {
                    dvd dvdVar4 = dvdVar2.b;
                    if (dvdVar2.a != null) {
                        dvdVar3 = dvdVar2;
                    } else if (dvdVar3 != null) {
                        dvdVar3.b = dvdVar4;
                        if (dvdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, dvdVar2, dvdVar4)) {
                    }
                    dvdVar2 = dvdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
