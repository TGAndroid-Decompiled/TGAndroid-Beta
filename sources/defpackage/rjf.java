package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class rjf extends gcf {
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
                c = unsafe.objectFieldOffset(ujf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(ujf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(ujf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(sjf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(sjf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                okb.i(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            okb.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final ojf a(ujf ujfVar) {
        ojf ojfVar;
        ojf ojfVar2 = ojf.d;
        do {
            ojfVar = ujfVar.b;
            if (ojfVar2 == ojfVar) {
                break;
            }
        } while (!e(ujfVar, ojfVar, ojfVar2));
        return ojfVar;
    }

    @Override
    public final sjf b(ujf ujfVar) {
        sjf sjfVar;
        sjf sjfVar2 = sjf.c;
        do {
            sjfVar = ujfVar.c;
            if (sjfVar2 == sjfVar) {
                break;
            }
        } while (!g(ujfVar, sjfVar, sjfVar2));
        return sjfVar;
    }

    @Override
    public final void c(sjf sjfVar, sjf sjfVar2) {
        a.putObject(sjfVar, f, sjfVar2);
    }

    @Override
    public final void d(sjf sjfVar, Thread thread) {
        a.putObject(sjfVar, e, thread);
    }

    @Override
    public final boolean e(ujf ujfVar, ojf ojfVar, ojf ojfVar2) {
        return kcf.a(a, ujfVar, b, ojfVar, ojfVar2);
    }

    @Override
    public final boolean f(ujf ujfVar, Object obj, Object obj2) {
        return kcf.a(a, ujfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(ujf ujfVar, sjf sjfVar, sjf sjfVar2) {
        return kcf.a(a, ujfVar, c, sjfVar, sjfVar2);
    }
}
