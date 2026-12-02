package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class anf extends tff {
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
                c = unsafe.objectFieldOffset(dnf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(dnf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(dnf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(bnf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(bnf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                knb.h(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            rkc.f("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final xmf a(dnf dnfVar) {
        xmf xmfVar;
        xmf xmfVar2 = xmf.d;
        do {
            xmfVar = dnfVar.b;
            if (xmfVar2 == xmfVar) {
                break;
            }
        } while (!e(dnfVar, xmfVar, xmfVar2));
        return xmfVar;
    }

    @Override
    public final bnf b(dnf dnfVar) {
        bnf bnfVar;
        bnf bnfVar2 = bnf.c;
        do {
            bnfVar = dnfVar.c;
            if (bnfVar2 == bnfVar) {
                break;
            }
        } while (!g(dnfVar, bnfVar, bnfVar2));
        return bnfVar;
    }

    @Override
    public final void c(bnf bnfVar, bnf bnfVar2) {
        a.putObject(bnfVar, f, bnfVar2);
    }

    @Override
    public final void d(bnf bnfVar, Thread thread) {
        a.putObject(bnfVar, e, thread);
    }

    @Override
    public final boolean e(dnf dnfVar, xmf xmfVar, xmf xmfVar2) {
        return xff.a(a, dnfVar, b, xmfVar, xmfVar2);
    }

    @Override
    public final boolean f(dnf dnfVar, Object obj, Object obj2) {
        return xff.a(a, dnfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(dnf dnfVar, bnf bnfVar, bnf bnfVar2) {
        return xff.a(a, dnfVar, c, bnfVar, bnfVar2);
    }
}
