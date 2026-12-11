package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class fpf extends fif {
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
                c = unsafe.objectFieldOffset(ipf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(ipf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(ipf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(gpf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(gpf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                xpb.f(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            odc.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final cpf a(ipf ipfVar) {
        cpf cpfVar;
        cpf cpfVar2 = cpf.d;
        do {
            cpfVar = ipfVar.b;
            if (cpfVar2 == cpfVar) {
                break;
            }
        } while (!e(ipfVar, cpfVar, cpfVar2));
        return cpfVar;
    }

    @Override
    public final gpf b(ipf ipfVar) {
        gpf gpfVar;
        gpf gpfVar2 = gpf.c;
        do {
            gpfVar = ipfVar.c;
            if (gpfVar2 == gpfVar) {
                break;
            }
        } while (!g(ipfVar, gpfVar, gpfVar2));
        return gpfVar;
    }

    @Override
    public final void c(gpf gpfVar, gpf gpfVar2) {
        a.putObject(gpfVar, f, gpfVar2);
    }

    @Override
    public final void d(gpf gpfVar, Thread thread) {
        a.putObject(gpfVar, e, thread);
    }

    @Override
    public final boolean e(ipf ipfVar, cpf cpfVar, cpf cpfVar2) {
        return zif.b(a, ipfVar, b, cpfVar, cpfVar2);
    }

    @Override
    public final boolean f(ipf ipfVar, Object obj, Object obj2) {
        return zif.b(a, ipfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(ipf ipfVar, gpf gpfVar, gpf gpfVar2) {
        return zif.b(a, ipfVar, c, gpfVar, gpfVar2);
    }
}
