package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class mrf extends nkf {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(prf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(prf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(prf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(nrf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(nrf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                vrb.c(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            rfc.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final jrf a(prf prfVar) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.d;
        do {
            jrfVar = prfVar.b;
            if (jrfVar2 == jrfVar) {
                break;
            }
        } while (!e(prfVar, jrfVar, jrfVar2));
        return jrfVar;
    }

    @Override
    public final nrf b(prf prfVar) {
        nrf nrfVar;
        nrf nrfVar2 = nrf.c;
        do {
            nrfVar = prfVar.c;
            if (nrfVar2 == nrfVar) {
                break;
            }
        } while (!g(prfVar, nrfVar, nrfVar2));
        return nrfVar;
    }

    @Override
    public final void c(nrf nrfVar, nrf nrfVar2) {
        a.putObject(nrfVar, f, nrfVar2);
    }

    @Override
    public final void d(nrf nrfVar, Thread thread) {
        a.putObject(nrfVar, e, thread);
    }

    @Override
    public final boolean e(prf prfVar, jrf jrfVar, jrf jrfVar2) {
        return olf.a(a, prfVar, b, jrfVar, jrfVar2);
    }

    @Override
    public final boolean f(prf prfVar, Object obj, Object obj2) {
        return olf.a(a, prfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(prf prfVar, nrf nrfVar, nrf nrfVar2) {
        return olf.a(a, prfVar, c, nrfVar, nrfVar2);
    }
}
