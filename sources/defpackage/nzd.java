package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class nzd extends ahf {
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
                c = unsafe.objectFieldOffset(uzd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(uzd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(uzd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(ozd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(ozd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                trb.c(e2);
            }
        } catch (PrivilegedActionException e3) {
            pfc.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final gzd a(m4e m4eVar) {
        gzd gzdVar;
        gzd gzdVar2 = gzd.d;
        do {
            gzdVar = m4eVar.b;
            if (gzdVar2 == gzdVar) {
                break;
            }
        } while (!e(m4eVar, gzdVar, gzdVar2));
        return gzdVar;
    }

    @Override
    public final ozd b(m4e m4eVar) {
        ozd ozdVar;
        ozd ozdVar2 = ozd.c;
        do {
            ozdVar = m4eVar.c;
            if (ozdVar2 == ozdVar) {
                break;
            }
        } while (!g(m4eVar, ozdVar, ozdVar2));
        return ozdVar;
    }

    @Override
    public final void c(ozd ozdVar, ozd ozdVar2) {
        a.putObject(ozdVar, f, ozdVar2);
    }

    @Override
    public final void d(ozd ozdVar, Thread thread) {
        a.putObject(ozdVar, e, thread);
    }

    @Override
    public final boolean e(m4e m4eVar, gzd gzdVar, gzd gzdVar2) {
        return dhf.a(a, m4eVar, b, gzdVar, gzdVar2);
    }

    @Override
    public final boolean f(uzd uzdVar, Object obj, Object obj2) {
        return dhf.a(a, uzdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(uzd uzdVar, ozd ozdVar, ozd ozdVar2) {
        return dhf.a(a, uzdVar, c, ozdVar, ozdVar2);
    }
}
