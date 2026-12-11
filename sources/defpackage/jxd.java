package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class jxd extends vef {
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
                c = unsafe.objectFieldOffset(qxd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(qxd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(qxd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(kxd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(kxd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                xpb.f(e2);
            }
        } catch (PrivilegedActionException e3) {
            odc.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final cxd a(i2e i2eVar) {
        cxd cxdVar;
        cxd cxdVar2 = cxd.d;
        do {
            cxdVar = i2eVar.b;
            if (cxdVar2 == cxdVar) {
                break;
            }
        } while (!e(i2eVar, cxdVar, cxdVar2));
        return cxdVar;
    }

    @Override
    public final kxd b(i2e i2eVar) {
        kxd kxdVar;
        kxd kxdVar2 = kxd.c;
        do {
            kxdVar = i2eVar.c;
            if (kxdVar2 == kxdVar) {
                break;
            }
        } while (!g(i2eVar, kxdVar, kxdVar2));
        return kxdVar;
    }

    @Override
    public final void c(kxd kxdVar, kxd kxdVar2) {
        a.putObject(kxdVar, f, kxdVar2);
    }

    @Override
    public final void d(kxd kxdVar, Thread thread) {
        a.putObject(kxdVar, e, thread);
    }

    @Override
    public final boolean e(i2e i2eVar, cxd cxdVar, cxd cxdVar2) {
        return xef.a(a, i2eVar, b, cxdVar, cxdVar2);
    }

    @Override
    public final boolean f(qxd qxdVar, Object obj, Object obj2) {
        return xef.a(a, qxdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(qxd qxdVar, kxd kxdVar, kxd kxdVar2) {
        return xef.a(a, qxdVar, c, kxdVar, kxdVar2);
    }
}
