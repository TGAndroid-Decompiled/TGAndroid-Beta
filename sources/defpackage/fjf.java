package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class fjf extends ubf {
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
                c = unsafe.objectFieldOffset(ijf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(ijf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(ijf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(gjf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(gjf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                wtb.m(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            wtb.j("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final cjf a(ijf ijfVar) {
        cjf cjfVar;
        cjf cjfVar2 = cjf.d;
        do {
            cjfVar = ijfVar.b;
            if (cjfVar2 == cjfVar) {
                break;
            }
        } while (!e(ijfVar, cjfVar, cjfVar2));
        return cjfVar;
    }

    @Override
    public final gjf b(ijf ijfVar) {
        gjf gjfVar;
        gjf gjfVar2 = gjf.c;
        do {
            gjfVar = ijfVar.c;
            if (gjfVar2 == gjfVar) {
                break;
            }
        } while (!g(ijfVar, gjfVar, gjfVar2));
        return gjfVar;
    }

    @Override
    public final void c(gjf gjfVar, gjf gjfVar2) {
        a.putObject(gjfVar, f, gjfVar2);
    }

    @Override
    public final void d(gjf gjfVar, Thread thread) {
        a.putObject(gjfVar, e, thread);
    }

    @Override
    public final boolean e(ijf ijfVar, cjf cjfVar, cjf cjfVar2) {
        return ybf.a(a, ijfVar, b, cjfVar, cjfVar2);
    }

    @Override
    public final boolean f(ijf ijfVar, Object obj, Object obj2) {
        return ybf.a(a, ijfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(ijf ijfVar, gjf gjfVar, gjf gjfVar2) {
        return ybf.a(a, ijfVar, c, gjfVar, gjfVar2);
    }
}
