package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class uof extends rhf {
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
                c = unsafe.objectFieldOffset(xof.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(xof.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(xof.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(vof.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(vof.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                fpb.d(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            lec.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final rof a(xof xofVar) {
        rof rofVar;
        rof rofVar2 = rof.d;
        do {
            rofVar = xofVar.b;
            if (rofVar2 == rofVar) {
                break;
            }
        } while (!e(xofVar, rofVar, rofVar2));
        return rofVar;
    }

    @Override
    public final vof b(xof xofVar) {
        vof vofVar;
        vof vofVar2 = vof.c;
        do {
            vofVar = xofVar.c;
            if (vofVar2 == vofVar) {
                break;
            }
        } while (!g(xofVar, vofVar, vofVar2));
        return vofVar;
    }

    @Override
    public final void c(vof vofVar, vof vofVar2) {
        a.putObject(vofVar, f, vofVar2);
    }

    @Override
    public final void d(vof vofVar, Thread thread) {
        a.putObject(vofVar, e, thread);
    }

    @Override
    public final boolean e(xof xofVar, rof rofVar, rof rofVar2) {
        return whf.a(a, xofVar, b, rofVar, rofVar2);
    }

    @Override
    public final boolean f(xof xofVar, Object obj, Object obj2) {
        return whf.a(a, xofVar, d, obj, obj2);
    }

    @Override
    public final boolean g(xof xofVar, vof vofVar, vof vofVar2) {
        return whf.a(a, xofVar, c, vofVar, vofVar2);
    }
}
