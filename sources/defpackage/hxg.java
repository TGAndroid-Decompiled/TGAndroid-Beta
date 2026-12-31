package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class hxg extends uhi {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 1));
            }
            try {
                c = unsafe.objectFieldOffset(oxg.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(oxg.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(oxg.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(ixg.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(ixg.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                une.c(e2);
            }
        } catch (PrivilegedActionException e3) {
            v8f.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final axg a(f2h f2hVar) {
        axg axgVar;
        axg axgVar2 = axg.d;
        do {
            axgVar = f2hVar.b;
            if (axgVar2 == axgVar) {
                break;
            }
        } while (!e(f2hVar, axgVar, axgVar2));
        return axgVar;
    }

    @Override
    public final ixg b(f2h f2hVar) {
        ixg ixgVar;
        ixg ixgVar2 = ixg.c;
        do {
            ixgVar = f2hVar.c;
            if (ixgVar2 == ixgVar) {
                break;
            }
        } while (!g(f2hVar, ixgVar, ixgVar2));
        return ixgVar;
    }

    @Override
    public final void c(ixg ixgVar, ixg ixgVar2) {
        a.putObject(ixgVar, f, ixgVar2);
    }

    @Override
    public final void d(ixg ixgVar, Thread thread) {
        a.putObject(ixgVar, e, thread);
    }

    @Override
    public final boolean e(f2h f2hVar, axg axgVar, axg axgVar2) {
        return zhi.a(a, f2hVar, b, axgVar, axgVar2);
    }

    @Override
    public final boolean f(oxg oxgVar, Object obj, Object obj2) {
        return zhi.a(a, oxgVar, d, obj, obj2);
    }

    @Override
    public final boolean g(oxg oxgVar, ixg ixgVar, ixg ixgVar2) {
        return zhi.a(a, oxgVar, c, ixgVar, ixgVar2);
    }
}
