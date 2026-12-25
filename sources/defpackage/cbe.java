package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class cbe extends ysf {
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
                c = unsafe.objectFieldOffset(jbe.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(jbe.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(jbe.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(dbe.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(dbe.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                qac.k(e2);
            }
        } catch (PrivilegedActionException e3) {
            qac.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final vae a(age ageVar) {
        vae vaeVar;
        vae vaeVar2 = vae.d;
        do {
            vaeVar = ageVar.b;
            if (vaeVar2 == vaeVar) {
                break;
            }
        } while (!e(ageVar, vaeVar, vaeVar2));
        return vaeVar;
    }

    @Override
    public final dbe b(age ageVar) {
        dbe dbeVar;
        dbe dbeVar2 = dbe.c;
        do {
            dbeVar = ageVar.c;
            if (dbeVar2 == dbeVar) {
                break;
            }
        } while (!g(ageVar, dbeVar, dbeVar2));
        return dbeVar;
    }

    @Override
    public final void c(dbe dbeVar, dbe dbeVar2) {
        a.putObject(dbeVar, f, dbeVar2);
    }

    @Override
    public final void d(dbe dbeVar, Thread thread) {
        a.putObject(dbeVar, e, thread);
    }

    @Override
    public final boolean e(age ageVar, vae vaeVar, vae vaeVar2) {
        return atf.a(a, ageVar, b, vaeVar, vaeVar2);
    }

    @Override
    public final boolean f(jbe jbeVar, Object obj, Object obj2) {
        return atf.a(a, jbeVar, d, obj, obj2);
    }

    @Override
    public final boolean g(jbe jbeVar, dbe dbeVar, dbe dbeVar2) {
        return atf.a(a, jbeVar, c, dbeVar, dbeVar2);
    }
}
