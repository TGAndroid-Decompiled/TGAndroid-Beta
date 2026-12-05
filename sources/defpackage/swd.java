package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class swd extends def {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(zwd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(zwd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(zwd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(twd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(twd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                xob.d(e2);
            }
        } catch (PrivilegedActionException e3) {
            ucc.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final lwd a(r1e r1eVar) {
        lwd lwdVar;
        lwd lwdVar2 = lwd.d;
        do {
            lwdVar = r1eVar.b;
            if (lwdVar2 == lwdVar) {
                break;
            }
        } while (!e(r1eVar, lwdVar, lwdVar2));
        return lwdVar;
    }

    @Override
    public final twd b(r1e r1eVar) {
        twd twdVar;
        twd twdVar2 = twd.c;
        do {
            twdVar = r1eVar.c;
            if (twdVar2 == twdVar) {
                break;
            }
        } while (!g(r1eVar, twdVar, twdVar2));
        return twdVar;
    }

    @Override
    public final void c(twd twdVar, twd twdVar2) {
        a.putObject(twdVar, f, twdVar2);
    }

    @Override
    public final void d(twd twdVar, Thread thread) {
        a.putObject(twdVar, e, thread);
    }

    @Override
    public final boolean e(r1e r1eVar, lwd lwdVar, lwd lwdVar2) {
        return fef.a(a, r1eVar, b, lwdVar, lwdVar2);
    }

    @Override
    public final boolean f(zwd zwdVar, Object obj, Object obj2) {
        return fef.a(a, zwdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(zwd zwdVar, twd twdVar, twd twdVar2) {
        return fef.a(a, zwdVar, c, twdVar, twdVar2);
    }
}
