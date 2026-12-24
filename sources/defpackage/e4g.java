package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class e4g extends xyf {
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
                c = unsafe.objectFieldOffset(h4g.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(h4g.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(h4g.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(f4g.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(f4g.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                w5c.m(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            w5c.i("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final b4g a(h4g h4gVar) {
        b4g b4gVar;
        b4g b4gVar2 = b4g.d;
        do {
            b4gVar = h4gVar.b;
            if (b4gVar2 == b4gVar) {
                break;
            }
        } while (!e(h4gVar, b4gVar, b4gVar2));
        return b4gVar;
    }

    @Override
    public final f4g b(h4g h4gVar) {
        f4g f4gVar;
        f4g f4gVar2 = f4g.c;
        do {
            f4gVar = h4gVar.c;
            if (f4gVar2 == f4gVar) {
                break;
            }
        } while (!g(h4gVar, f4gVar, f4gVar2));
        return f4gVar;
    }

    @Override
    public final void c(f4g f4gVar, f4g f4gVar2) {
        a.putObject(f4gVar, f, f4gVar2);
    }

    @Override
    public final void d(f4g f4gVar, Thread thread) {
        a.putObject(f4gVar, e, thread);
    }

    @Override
    public final boolean e(h4g h4gVar, b4g b4gVar, b4g b4gVar2) {
        return azf.a(a, h4gVar, b, b4gVar, b4gVar2);
    }

    @Override
    public final boolean f(h4g h4gVar, Object obj, Object obj2) {
        return azf.a(a, h4gVar, d, obj, obj2);
    }

    @Override
    public final boolean g(h4g h4gVar, f4g f4gVar, f4g f4gVar2) {
        return azf.a(a, h4gVar, c, f4gVar, f4gVar2);
    }
}
