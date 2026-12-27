package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class knh extends jih {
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
                c = unsafe.objectFieldOffset(nnh.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(nnh.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(nnh.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(lnh.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(lnh.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                zwd.j(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            zwd.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final hnh a(nnh nnhVar) {
        hnh hnhVar;
        hnh hnhVar2 = hnh.d;
        do {
            hnhVar = nnhVar.b;
            if (hnhVar2 == hnhVar) {
                break;
            }
        } while (!e(nnhVar, hnhVar, hnhVar2));
        return hnhVar;
    }

    @Override
    public final lnh b(nnh nnhVar) {
        lnh lnhVar;
        lnh lnhVar2 = lnh.c;
        do {
            lnhVar = nnhVar.c;
            if (lnhVar2 == lnhVar) {
                break;
            }
        } while (!g(nnhVar, lnhVar, lnhVar2));
        return lnhVar;
    }

    @Override
    public final void c(lnh lnhVar, lnh lnhVar2) {
        a.putObject(lnhVar, f, lnhVar2);
    }

    @Override
    public final void d(lnh lnhVar, Thread thread) {
        a.putObject(lnhVar, e, thread);
    }

    @Override
    public final boolean e(nnh nnhVar, hnh hnhVar, hnh hnhVar2) {
        return mih.a(a, nnhVar, b, hnhVar, hnhVar2);
    }

    @Override
    public final boolean f(nnh nnhVar, Object obj, Object obj2) {
        return mih.a(a, nnhVar, d, obj, obj2);
    }

    @Override
    public final boolean g(nnh nnhVar, lnh lnhVar, lnh lnhVar2) {
        return mih.a(a, nnhVar, c, lnhVar, lnhVar2);
    }
}
