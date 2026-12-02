package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class dvd extends lcf {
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
                c = unsafe.objectFieldOffset(kvd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(kvd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(kvd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(evd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(evd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                knb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            rkc.f("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final wud a(c0e c0eVar) {
        wud wudVar;
        wud wudVar2 = wud.d;
        do {
            wudVar = c0eVar.b;
            if (wudVar2 == wudVar) {
                break;
            }
        } while (!e(c0eVar, wudVar, wudVar2));
        return wudVar;
    }

    @Override
    public final evd b(c0e c0eVar) {
        evd evdVar;
        evd evdVar2 = evd.c;
        do {
            evdVar = c0eVar.c;
            if (evdVar2 == evdVar) {
                break;
            }
        } while (!g(c0eVar, evdVar, evdVar2));
        return evdVar;
    }

    @Override
    public final void c(evd evdVar, evd evdVar2) {
        a.putObject(evdVar, f, evdVar2);
    }

    @Override
    public final void d(evd evdVar, Thread thread) {
        a.putObject(evdVar, e, thread);
    }

    @Override
    public final boolean e(c0e c0eVar, wud wudVar, wud wudVar2) {
        return pcf.a(a, c0eVar, b, wudVar, wudVar2);
    }

    @Override
    public final boolean f(kvd kvdVar, Object obj, Object obj2) {
        return pcf.a(a, kvdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(kvd kvdVar, evd evdVar, evd evdVar2) {
        return pcf.a(a, kvdVar, c, evdVar, evdVar2);
    }
}
