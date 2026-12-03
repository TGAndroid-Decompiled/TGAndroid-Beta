package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class cvd extends kcf {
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
                c = unsafe.objectFieldOffset(jvd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(jvd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(jvd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(dvd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(dvd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                knb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            rkc.f("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final vud a(b0e b0eVar) {
        vud vudVar;
        vud vudVar2 = vud.d;
        do {
            vudVar = b0eVar.b;
            if (vudVar2 == vudVar) {
                break;
            }
        } while (!e(b0eVar, vudVar, vudVar2));
        return vudVar;
    }

    @Override
    public final dvd b(b0e b0eVar) {
        dvd dvdVar;
        dvd dvdVar2 = dvd.c;
        do {
            dvdVar = b0eVar.c;
            if (dvdVar2 == dvdVar) {
                break;
            }
        } while (!g(b0eVar, dvdVar, dvdVar2));
        return dvdVar;
    }

    @Override
    public final void c(dvd dvdVar, dvd dvdVar2) {
        a.putObject(dvdVar, f, dvdVar2);
    }

    @Override
    public final void d(dvd dvdVar, Thread thread) {
        a.putObject(dvdVar, e, thread);
    }

    @Override
    public final boolean e(b0e b0eVar, vud vudVar, vud vudVar2) {
        return ocf.a(a, b0eVar, b, vudVar, vudVar2);
    }

    @Override
    public final boolean f(jvd jvdVar, Object obj, Object obj2) {
        return ocf.a(a, jvdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(jvd jvdVar, dvd dvdVar, dvd dvdVar2) {
        return ocf.a(a, jvdVar, c, dvdVar, dvdVar2);
    }
}
