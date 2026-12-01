package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class amf extends tef {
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
                c = unsafe.objectFieldOffset(dmf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(dmf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(dmf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(bmf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(bmf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                rmb.h(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            nic.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final xlf a(dmf dmfVar) {
        xlf xlfVar;
        xlf xlfVar2 = xlf.d;
        do {
            xlfVar = dmfVar.b;
            if (xlfVar2 == xlfVar) {
                break;
            }
        } while (!e(dmfVar, xlfVar, xlfVar2));
        return xlfVar;
    }

    @Override
    public final bmf b(dmf dmfVar) {
        bmf bmfVar;
        bmf bmfVar2 = bmf.c;
        do {
            bmfVar = dmfVar.c;
            if (bmfVar2 == bmfVar) {
                break;
            }
        } while (!g(dmfVar, bmfVar, bmfVar2));
        return bmfVar;
    }

    @Override
    public final void c(bmf bmfVar, bmf bmfVar2) {
        a.putObject(bmfVar, f, bmfVar2);
    }

    @Override
    public final void d(bmf bmfVar, Thread thread) {
        a.putObject(bmfVar, e, thread);
    }

    @Override
    public final boolean e(dmf dmfVar, xlf xlfVar, xlf xlfVar2) {
        return xef.a(a, dmfVar, b, xlfVar, xlfVar2);
    }

    @Override
    public final boolean f(dmf dmfVar, Object obj, Object obj2) {
        return xef.a(a, dmfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(dmf dmfVar, bmf bmfVar, bmf bmfVar2) {
        return xef.a(a, dmfVar, c, bmfVar, bmfVar2);
    }
}
