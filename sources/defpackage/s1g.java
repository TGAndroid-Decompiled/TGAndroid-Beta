package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class s1g extends kwf {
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
                c = unsafe.objectFieldOffset(v1g.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(v1g.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(v1g.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(t1g.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(t1g.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                nhc.n(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            nhc.k("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final p1g a(v1g v1gVar) {
        p1g p1gVar;
        p1g p1gVar2 = p1g.d;
        do {
            p1gVar = v1gVar.b;
            if (p1gVar2 == p1gVar) {
                break;
            }
        } while (!e(v1gVar, p1gVar, p1gVar2));
        return p1gVar;
    }

    @Override
    public final t1g b(v1g v1gVar) {
        t1g t1gVar;
        t1g t1gVar2 = t1g.c;
        do {
            t1gVar = v1gVar.c;
            if (t1gVar2 == t1gVar) {
                break;
            }
        } while (!g(v1gVar, t1gVar, t1gVar2));
        return t1gVar;
    }

    @Override
    public final void c(t1g t1gVar, t1g t1gVar2) {
        a.putObject(t1gVar, f, t1gVar2);
    }

    @Override
    public final void d(t1g t1gVar, Thread thread) {
        a.putObject(t1gVar, e, thread);
    }

    @Override
    public final boolean e(v1g v1gVar, p1g p1gVar, p1g p1gVar2) {
        return nwf.a(a, v1gVar, b, p1gVar, p1gVar2);
    }

    @Override
    public final boolean f(v1g v1gVar, Object obj, Object obj2) {
        return nwf.a(a, v1gVar, d, obj, obj2);
    }

    @Override
    public final boolean g(v1g v1gVar, t1g t1gVar, t1g t1gVar2) {
        return nwf.a(a, v1gVar, c, t1gVar, t1gVar2);
    }
}
