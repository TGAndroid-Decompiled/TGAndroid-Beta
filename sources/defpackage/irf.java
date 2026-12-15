package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class irf extends jkf {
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
                c = unsafe.objectFieldOffset(lrf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(lrf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(lrf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(jrf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(jrf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                prb.c(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            nfc.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final frf a(lrf lrfVar) {
        frf frfVar;
        frf frfVar2 = frf.d;
        do {
            frfVar = lrfVar.b;
            if (frfVar2 == frfVar) {
                break;
            }
        } while (!e(lrfVar, frfVar, frfVar2));
        return frfVar;
    }

    @Override
    public final jrf b(lrf lrfVar) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.c;
        do {
            jrfVar = lrfVar.c;
            if (jrfVar2 == jrfVar) {
                break;
            }
        } while (!g(lrfVar, jrfVar, jrfVar2));
        return jrfVar;
    }

    @Override
    public final void c(jrf jrfVar, jrf jrfVar2) {
        a.putObject(jrfVar, f, jrfVar2);
    }

    @Override
    public final void d(jrf jrfVar, Thread thread) {
        a.putObject(jrfVar, e, thread);
    }

    @Override
    public final boolean e(lrf lrfVar, frf frfVar, frf frfVar2) {
        return klf.a(a, lrfVar, b, frfVar, frfVar2);
    }

    @Override
    public final boolean f(lrf lrfVar, Object obj, Object obj2) {
        return klf.a(a, lrfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(lrf lrfVar, jrf jrfVar, jrf jrfVar2) {
        return klf.a(a, lrfVar, c, jrfVar, jrfVar2);
    }
}
