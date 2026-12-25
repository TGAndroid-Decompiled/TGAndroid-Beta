package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class v2g extends pxf {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(y2g.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(y2g.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(y2g.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(w2g.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(w2g.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                qac.k(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            qac.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final s2g a(y2g y2gVar) {
        s2g s2gVar;
        s2g s2gVar2 = s2g.d;
        do {
            s2gVar = y2gVar.b;
            if (s2gVar2 == s2gVar) {
                break;
            }
        } while (!e(y2gVar, s2gVar, s2gVar2));
        return s2gVar;
    }

    @Override
    public final w2g b(y2g y2gVar) {
        w2g w2gVar;
        w2g w2gVar2 = w2g.c;
        do {
            w2gVar = y2gVar.c;
            if (w2gVar2 == w2gVar) {
                break;
            }
        } while (!g(y2gVar, w2gVar, w2gVar2));
        return w2gVar;
    }

    @Override
    public final void c(w2g w2gVar, w2g w2gVar2) {
        a.putObject(w2gVar, f, w2gVar2);
    }

    @Override
    public final void d(w2g w2gVar, Thread thread) {
        a.putObject(w2gVar, e, thread);
    }

    @Override
    public final boolean e(y2g y2gVar, s2g s2gVar, s2g s2gVar2) {
        return txf.a(a, y2gVar, b, s2gVar, s2gVar2);
    }

    @Override
    public final boolean f(y2g y2gVar, Object obj, Object obj2) {
        return txf.a(a, y2gVar, d, obj, obj2);
    }

    @Override
    public final boolean g(y2g y2gVar, w2g w2gVar, w2g w2gVar2) {
        return txf.a(a, y2gVar, c, w2gVar, w2gVar2);
    }
}
