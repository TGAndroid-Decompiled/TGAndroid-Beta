package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class lzd extends ygf {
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
                c = unsafe.objectFieldOffset(szd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(szd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(szd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(mzd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(mzd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                prb.c(e2);
            }
        } catch (PrivilegedActionException e3) {
            nfc.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final ezd a(k4e k4eVar) {
        ezd ezdVar;
        ezd ezdVar2 = ezd.d;
        do {
            ezdVar = k4eVar.b;
            if (ezdVar2 == ezdVar) {
                break;
            }
        } while (!e(k4eVar, ezdVar, ezdVar2));
        return ezdVar;
    }

    @Override
    public final mzd b(k4e k4eVar) {
        mzd mzdVar;
        mzd mzdVar2 = mzd.c;
        do {
            mzdVar = k4eVar.c;
            if (mzdVar2 == mzdVar) {
                break;
            }
        } while (!g(k4eVar, mzdVar, mzdVar2));
        return mzdVar;
    }

    @Override
    public final void c(mzd mzdVar, mzd mzdVar2) {
        a.putObject(mzdVar, f, mzdVar2);
    }

    @Override
    public final void d(mzd mzdVar, Thread thread) {
        a.putObject(mzdVar, e, thread);
    }

    @Override
    public final boolean e(k4e k4eVar, ezd ezdVar, ezd ezdVar2) {
        return bhf.a(a, k4eVar, b, ezdVar, ezdVar2);
    }

    @Override
    public final boolean f(szd szdVar, Object obj, Object obj2) {
        return bhf.a(a, szdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(szd szdVar, mzd mzdVar, mzd mzdVar2) {
        return bhf.a(a, szdVar, c, mzdVar, mzdVar2);
    }
}
