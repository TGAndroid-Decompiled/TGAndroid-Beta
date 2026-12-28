package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class sdi extends e9i {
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
                c = unsafe.objectFieldOffset(vdi.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(vdi.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(vdi.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(tdi.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(tdi.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                wte.l(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            wte.i("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final pdi a(vdi vdiVar) {
        pdi pdiVar;
        pdi pdiVar2 = pdi.d;
        do {
            pdiVar = vdiVar.b;
            if (pdiVar2 == pdiVar) {
                break;
            }
        } while (!e(vdiVar, pdiVar, pdiVar2));
        return pdiVar;
    }

    @Override
    public final tdi b(vdi vdiVar) {
        tdi tdiVar;
        tdi tdiVar2 = tdi.c;
        do {
            tdiVar = vdiVar.c;
            if (tdiVar2 == tdiVar) {
                break;
            }
        } while (!g(vdiVar, tdiVar, tdiVar2));
        return tdiVar;
    }

    @Override
    public final void c(tdi tdiVar, tdi tdiVar2) {
        a.putObject(tdiVar, f, tdiVar2);
    }

    @Override
    public final void d(tdi tdiVar, Thread thread) {
        a.putObject(tdiVar, e, thread);
    }

    @Override
    public final boolean e(vdi vdiVar, pdi pdiVar, pdi pdiVar2) {
        return s9i.a(a, vdiVar, b, pdiVar, pdiVar2);
    }

    @Override
    public final boolean f(vdi vdiVar, Object obj, Object obj2) {
        return s9i.a(a, vdiVar, d, obj, obj2);
    }

    @Override
    public final boolean g(vdi vdiVar, tdi tdiVar, tdi tdiVar2) {
        return s9i.a(a, vdiVar, c, tdiVar, tdiVar2);
    }
}
