package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class svf extends qdh {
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
                c = unsafe.objectFieldOffset(zvf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(zvf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(zvf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(tvf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(tvf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                zwd.j(e2);
            }
        } catch (PrivilegedActionException e3) {
            zwd.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final lvf a(p0g p0gVar) {
        lvf lvfVar;
        lvf lvfVar2 = lvf.d;
        do {
            lvfVar = p0gVar.b;
            if (lvfVar2 == lvfVar) {
                break;
            }
        } while (!e(p0gVar, lvfVar, lvfVar2));
        return lvfVar;
    }

    @Override
    public final tvf b(p0g p0gVar) {
        tvf tvfVar;
        tvf tvfVar2 = tvf.c;
        do {
            tvfVar = p0gVar.c;
            if (tvfVar2 == tvfVar) {
                break;
            }
        } while (!g(p0gVar, tvfVar, tvfVar2));
        return tvfVar;
    }

    @Override
    public final void c(tvf tvfVar, tvf tvfVar2) {
        a.putObject(tvfVar, f, tvfVar2);
    }

    @Override
    public final void d(tvf tvfVar, Thread thread) {
        a.putObject(tvfVar, e, thread);
    }

    @Override
    public final boolean e(p0g p0gVar, lvf lvfVar, lvf lvfVar2) {
        return sdh.a(a, p0gVar, b, lvfVar, lvfVar2);
    }

    @Override
    public final boolean f(zvf zvfVar, Object obj, Object obj2) {
        return sdh.a(a, zvfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(zvf zvfVar, tvf tvfVar, tvf tvfVar2) {
        return sdh.a(a, zvfVar, c, tvfVar, tvfVar2);
    }
}
