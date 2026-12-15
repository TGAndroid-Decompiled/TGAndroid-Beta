package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class bzd extends ogf {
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
                c = unsafe.objectFieldOffset(izd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(izd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(izd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(czd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(czd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                irb.c(e2);
            }
        } catch (PrivilegedActionException e3) {
            gfc.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final uyd a(a4e a4eVar) {
        uyd uydVar;
        uyd uydVar2 = uyd.d;
        do {
            uydVar = a4eVar.b;
            if (uydVar2 == uydVar) {
                break;
            }
        } while (!e(a4eVar, uydVar, uydVar2));
        return uydVar;
    }

    @Override
    public final czd b(a4e a4eVar) {
        czd czdVar;
        czd czdVar2 = czd.c;
        do {
            czdVar = a4eVar.c;
            if (czdVar2 == czdVar) {
                break;
            }
        } while (!g(a4eVar, czdVar, czdVar2));
        return czdVar;
    }

    @Override
    public final void c(czd czdVar, czd czdVar2) {
        a.putObject(czdVar, f, czdVar2);
    }

    @Override
    public final void d(czd czdVar, Thread thread) {
        a.putObject(czdVar, e, thread);
    }

    @Override
    public final boolean e(a4e a4eVar, uyd uydVar, uyd uydVar2) {
        return rgf.a(a, a4eVar, b, uydVar, uydVar2);
    }

    @Override
    public final boolean f(izd izdVar, Object obj, Object obj2) {
        return rgf.a(a, izdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(izd izdVar, czd czdVar, czd czdVar2) {
        return rgf.a(a, izdVar, c, czdVar, czdVar2);
    }
}
