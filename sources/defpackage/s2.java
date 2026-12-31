package defpackage;

import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;
public final class s2 extends bzg {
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
                ?? obj = new Object();
                try {
                    unsafe = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, obj);
                } catch (Exception unused2) {
                    unsafe = (Unsafe) obj.run();
                }
            }
            try {
                c = unsafe.objectFieldOffset(u2.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(u2.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(u2.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(t2.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(t2.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                une.c(e2);
            }
        } catch (Exception e3) {
            v8f.h("Could not initialize intrinsics", e3);
        }
    }

    @Override
    public final boolean a(o2 o2Var, l2 l2Var, l2 l2Var2) {
        while (true) {
            Unsafe unsafe = a;
            long j = b;
            o2 o2Var2 = o2Var;
            l2 l2Var3 = l2Var;
            l2 l2Var4 = l2Var2;
            if (unsafe.compareAndSwapObject(o2Var2, j, l2Var3, l2Var4)) {
                return true;
            }
            if (unsafe.getObject(o2Var2, j) != l2Var3) {
                return false;
            }
            o2Var = o2Var2;
            l2Var = l2Var3;
            l2Var2 = l2Var4;
        }
    }

    @Override
    public final boolean b(u2 u2Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = a;
            long j = d;
            u2 u2Var2 = u2Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(u2Var2, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(u2Var2, j) != obj3) {
                return false;
            }
            u2Var = u2Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override
    public final boolean c(u2 u2Var, t2 t2Var, t2 t2Var2) {
        while (true) {
            Unsafe unsafe = a;
            long j = c;
            u2 u2Var2 = u2Var;
            t2 t2Var3 = t2Var;
            t2 t2Var4 = t2Var2;
            if (unsafe.compareAndSwapObject(u2Var2, j, t2Var3, t2Var4)) {
                return true;
            }
            if (unsafe.getObject(u2Var2, j) != t2Var3) {
                return false;
            }
            u2Var = u2Var2;
            t2Var = t2Var3;
            t2Var2 = t2Var4;
        }
    }

    @Override
    public final l2 d(o2 o2Var) {
        l2 l2Var;
        l2 l2Var2 = l2.d;
        do {
            l2Var = o2Var.b;
            if (l2Var2 == l2Var) {
                break;
            }
        } while (!a(o2Var, l2Var, l2Var2));
        return l2Var;
    }

    @Override
    public final t2 e(o2 o2Var) {
        t2 t2Var;
        t2 t2Var2 = t2.c;
        do {
            t2Var = o2Var.c;
            if (t2Var2 == t2Var) {
                break;
            }
        } while (!c(o2Var, t2Var, t2Var2));
        return t2Var;
    }

    @Override
    public final void f(t2 t2Var, t2 t2Var2) {
        a.putObject(t2Var, f, t2Var2);
    }

    @Override
    public final void g(t2 t2Var, Thread thread) {
        a.putObject(t2Var, e, thread);
    }
}
