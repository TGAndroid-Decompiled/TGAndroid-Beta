package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class krf extends lkf {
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
                c = unsafe.objectFieldOffset(nrf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(nrf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(nrf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(lrf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(lrf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                trb.c(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            pfc.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final hrf a(nrf nrfVar) {
        hrf hrfVar;
        hrf hrfVar2 = hrf.d;
        do {
            hrfVar = nrfVar.b;
            if (hrfVar2 == hrfVar) {
                break;
            }
        } while (!e(nrfVar, hrfVar, hrfVar2));
        return hrfVar;
    }

    @Override
    public final lrf b(nrf nrfVar) {
        lrf lrfVar;
        lrf lrfVar2 = lrf.c;
        do {
            lrfVar = nrfVar.c;
            if (lrfVar2 == lrfVar) {
                break;
            }
        } while (!g(nrfVar, lrfVar, lrfVar2));
        return lrfVar;
    }

    @Override
    public final void c(lrf lrfVar, lrf lrfVar2) {
        a.putObject(lrfVar, f, lrfVar2);
    }

    @Override
    public final void d(lrf lrfVar, Thread thread) {
        a.putObject(lrfVar, e, thread);
    }

    @Override
    public final boolean e(nrf nrfVar, hrf hrfVar, hrf hrfVar2) {
        return mlf.a(a, nrfVar, b, hrfVar, hrfVar2);
    }

    @Override
    public final boolean f(nrf nrfVar, Object obj, Object obj2) {
        return mlf.a(a, nrfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(nrf nrfVar, lrf lrfVar, lrf lrfVar2) {
        return mlf.a(a, nrfVar, c, lrfVar, lrfVar2);
    }
}
