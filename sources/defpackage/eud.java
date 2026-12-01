package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class eud extends lbf {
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
                c = unsafe.objectFieldOffset(lud.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(lud.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(lud.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(fud.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(fud.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                rmb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            nic.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final xtd a(czd czdVar) {
        xtd xtdVar;
        xtd xtdVar2 = xtd.d;
        do {
            xtdVar = czdVar.b;
            if (xtdVar2 == xtdVar) {
                break;
            }
        } while (!e(czdVar, xtdVar, xtdVar2));
        return xtdVar;
    }

    @Override
    public final fud b(czd czdVar) {
        fud fudVar;
        fud fudVar2 = fud.c;
        do {
            fudVar = czdVar.c;
            if (fudVar2 == fudVar) {
                break;
            }
        } while (!g(czdVar, fudVar, fudVar2));
        return fudVar;
    }

    @Override
    public final void c(fud fudVar, fud fudVar2) {
        a.putObject(fudVar, f, fudVar2);
    }

    @Override
    public final void d(fud fudVar, Thread thread) {
        a.putObject(fudVar, e, thread);
    }

    @Override
    public final boolean e(czd czdVar, xtd xtdVar, xtd xtdVar2) {
        return pbf.a(a, czdVar, b, xtdVar, xtdVar2);
    }

    @Override
    public final boolean f(lud ludVar, Object obj, Object obj2) {
        return pbf.a(a, ludVar, d, obj, obj2);
    }

    @Override
    public final boolean g(lud ludVar, fud fudVar, fud fudVar2) {
        return pbf.a(a, ludVar, c, fudVar, fudVar2);
    }
}
