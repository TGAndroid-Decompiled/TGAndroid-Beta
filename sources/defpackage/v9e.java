package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class v9e extends srf {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(cae.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(cae.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(cae.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(w9e.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(w9e.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                nhc.n(e2);
            }
        } catch (PrivilegedActionException e3) {
            nhc.k("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final o9e a(tee teeVar) {
        o9e o9eVar;
        o9e o9eVar2 = o9e.d;
        do {
            o9eVar = teeVar.b;
            if (o9eVar2 == o9eVar) {
                break;
            }
        } while (!e(teeVar, o9eVar, o9eVar2));
        return o9eVar;
    }

    @Override
    public final w9e b(tee teeVar) {
        w9e w9eVar;
        w9e w9eVar2 = w9e.c;
        do {
            w9eVar = teeVar.c;
            if (w9eVar2 == w9eVar) {
                break;
            }
        } while (!g(teeVar, w9eVar, w9eVar2));
        return w9eVar;
    }

    @Override
    public final void c(w9e w9eVar, w9e w9eVar2) {
        a.putObject(w9eVar, f, w9eVar2);
    }

    @Override
    public final void d(w9e w9eVar, Thread thread) {
        a.putObject(w9eVar, e, thread);
    }

    @Override
    public final boolean e(tee teeVar, o9e o9eVar, o9e o9eVar2) {
        return vrf.a(a, teeVar, b, o9eVar, o9eVar2);
    }

    @Override
    public final boolean f(cae caeVar, Object obj, Object obj2) {
        return vrf.a(a, caeVar, d, obj, obj2);
    }

    @Override
    public final boolean g(cae caeVar, w9e w9eVar, w9e w9eVar2) {
        return vrf.a(a, caeVar, c, w9eVar, w9eVar2);
    }
}
