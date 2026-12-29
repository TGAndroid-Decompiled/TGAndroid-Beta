package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class mhi extends wci {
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
                c = unsafe.objectFieldOffset(phi.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(phi.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(phi.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(nhi.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(nhi.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                cze.i(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            cze.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final jhi a(phi phiVar) {
        jhi jhiVar;
        jhi jhiVar2 = jhi.d;
        do {
            jhiVar = phiVar.b;
            if (jhiVar2 == jhiVar) {
                break;
            }
        } while (!e(phiVar, jhiVar, jhiVar2));
        return jhiVar;
    }

    @Override
    public final nhi b(phi phiVar) {
        nhi nhiVar;
        nhi nhiVar2 = nhi.c;
        do {
            nhiVar = phiVar.c;
            if (nhiVar2 == nhiVar) {
                break;
            }
        } while (!g(phiVar, nhiVar, nhiVar2));
        return nhiVar;
    }

    @Override
    public final void c(nhi nhiVar, nhi nhiVar2) {
        a.putObject(nhiVar, f, nhiVar2);
    }

    @Override
    public final void d(nhi nhiVar, Thread thread) {
        a.putObject(nhiVar, e, thread);
    }

    @Override
    public final boolean e(phi phiVar, jhi jhiVar, jhi jhiVar2) {
        return kdi.a(a, phiVar, b, jhiVar, jhiVar2);
    }

    @Override
    public final boolean f(phi phiVar, Object obj, Object obj2) {
        return kdi.a(a, phiVar, d, obj, obj2);
    }

    @Override
    public final boolean g(phi phiVar, nhi nhiVar, nhi nhiVar2) {
        return kdi.a(a, phiVar, c, nhiVar, nhiVar2);
    }
}
