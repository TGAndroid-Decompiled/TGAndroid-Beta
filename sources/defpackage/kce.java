package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class kce extends fuf {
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
                c = unsafe.objectFieldOffset(rce.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(rce.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(rce.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(lce.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(lce.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                w5c.m(e2);
            }
        } catch (PrivilegedActionException e3) {
            w5c.i("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final dce a(jhe jheVar) {
        dce dceVar;
        dce dceVar2 = dce.d;
        do {
            dceVar = jheVar.b;
            if (dceVar2 == dceVar) {
                break;
            }
        } while (!e(jheVar, dceVar, dceVar2));
        return dceVar;
    }

    @Override
    public final lce b(jhe jheVar) {
        lce lceVar;
        lce lceVar2 = lce.c;
        do {
            lceVar = jheVar.c;
            if (lceVar2 == lceVar) {
                break;
            }
        } while (!g(jheVar, lceVar, lceVar2));
        return lceVar;
    }

    @Override
    public final void c(lce lceVar, lce lceVar2) {
        a.putObject(lceVar, f, lceVar2);
    }

    @Override
    public final void d(lce lceVar, Thread thread) {
        a.putObject(lceVar, e, thread);
    }

    @Override
    public final boolean e(jhe jheVar, dce dceVar, dce dceVar2) {
        return iuf.a(a, jheVar, b, dceVar, dceVar2);
    }

    @Override
    public final boolean f(rce rceVar, Object obj, Object obj2) {
        return iuf.a(a, rceVar, d, obj, obj2);
    }

    @Override
    public final boolean g(rce rceVar, lce lceVar, lce lceVar2) {
        return iuf.a(a, rceVar, c, lceVar, lceVar2);
    }
}
