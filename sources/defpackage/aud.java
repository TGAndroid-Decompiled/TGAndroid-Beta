package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class aud extends hbf {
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
                c = unsafe.objectFieldOffset(hud.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(hud.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(hud.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(bud.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(bud.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                nmb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            hic.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final ttd a(yyd yydVar) {
        ttd ttdVar;
        ttd ttdVar2 = ttd.d;
        do {
            ttdVar = yydVar.b;
            if (ttdVar2 == ttdVar) {
                break;
            }
        } while (!e(yydVar, ttdVar, ttdVar2));
        return ttdVar;
    }

    @Override
    public final bud b(yyd yydVar) {
        bud budVar;
        bud budVar2 = bud.c;
        do {
            budVar = yydVar.c;
            if (budVar2 == budVar) {
                break;
            }
        } while (!g(yydVar, budVar, budVar2));
        return budVar;
    }

    @Override
    public final void c(bud budVar, bud budVar2) {
        a.putObject(budVar, f, budVar2);
    }

    @Override
    public final void d(bud budVar, Thread thread) {
        a.putObject(budVar, e, thread);
    }

    @Override
    public final boolean e(yyd yydVar, ttd ttdVar, ttd ttdVar2) {
        return lbf.a(a, yydVar, b, ttdVar, ttdVar2);
    }

    @Override
    public final boolean f(hud hudVar, Object obj, Object obj2) {
        return lbf.a(a, hudVar, d, obj, obj2);
    }

    @Override
    public final boolean g(hud hudVar, bud budVar, bud budVar2) {
        return lbf.a(a, hudVar, c, budVar, budVar2);
    }
}
