package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class tpg extends a8i {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(aqg.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(aqg.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(aqg.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(upg.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(upg.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                cze.i(e2);
            }
        } catch (PrivilegedActionException e3) {
            cze.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final mpg a(rug rugVar) {
        mpg mpgVar;
        mpg mpgVar2 = mpg.d;
        do {
            mpgVar = rugVar.b;
            if (mpgVar2 == mpgVar) {
                break;
            }
        } while (!e(rugVar, mpgVar, mpgVar2));
        return mpgVar;
    }

    @Override
    public final upg b(rug rugVar) {
        upg upgVar;
        upg upgVar2 = upg.c;
        do {
            upgVar = rugVar.c;
            if (upgVar2 == upgVar) {
                break;
            }
        } while (!g(rugVar, upgVar, upgVar2));
        return upgVar;
    }

    @Override
    public final void c(upg upgVar, upg upgVar2) {
        a.putObject(upgVar, f, upgVar2);
    }

    @Override
    public final void d(upg upgVar, Thread thread) {
        a.putObject(upgVar, e, thread);
    }

    @Override
    public final boolean e(rug rugVar, mpg mpgVar, mpg mpgVar2) {
        return e8i.a(a, rugVar, b, mpgVar, mpgVar2);
    }

    @Override
    public final boolean f(aqg aqgVar, Object obj, Object obj2) {
        return e8i.a(a, aqgVar, d, obj, obj2);
    }

    @Override
    public final boolean g(aqg aqgVar, upg upgVar, upg upgVar2) {
        return e8i.a(a, aqgVar, c, upgVar, upgVar2);
    }
}
