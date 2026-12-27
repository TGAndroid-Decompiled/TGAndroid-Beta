package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;
public final class g86 implements n16 {
    public static final long b;
    public static final long c;
    public static final long d;
    private volatile Object _exceptionsHolder$volatile;
    private volatile int _isCompleting$volatile = 0;
    private volatile Object _rootCause$volatile;
    public final j28 a;

    static {
        Unsafe unsafe = cz.a;
        c = unsafe.objectFieldOffset(g86.class.getDeclaredField("_isCompleting$volatile"));
        d = unsafe.objectFieldOffset(g86.class.getDeclaredField("_rootCause$volatile"));
        b = unsafe.objectFieldOffset(g86.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public g86(j28 j28Var, Throwable th) {
        this.a = j28Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable c2 = c();
        if (c2 == null) {
            cz.a.putObjectVolatile(this, d, th);
        } else if (th != c2) {
            Unsafe unsafe = cz.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, th);
            } else if (objectVolatile instanceof Throwable) {
                if (th == objectVolatile) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(objectVolatile);
                arrayList.add(th);
                unsafe.putObjectVolatile(this, j, arrayList);
            } else if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
            } else {
                ye5.j(objectVolatile, "State is ");
            }
        }
    }

    @Override
    public final j28 b() {
        return this.a;
    }

    public final Throwable c() {
        return (Throwable) cz.a.getObjectVolatile(this, d);
    }

    public final boolean d() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (cz.a.getIntVolatile(this, c) != 0) {
            return true;
        }
        return false;
    }

    public final ArrayList f(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = cz.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else if (objectVolatile instanceof ArrayList) {
            arrayList = (ArrayList) objectVolatile;
        } else {
            ye5.j(objectVolatile, "State is ");
            return null;
        }
        Throwable c2 = c();
        if (c2 != null) {
            arrayList.add(0, c2);
        }
        if (th != null && !th.equals(c2)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, mmf.e);
        return arrayList;
    }

    @Override
    public final boolean isActive() {
        if (c() == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + c() + ", exceptions=" + cz.a.getObjectVolatile(this, b) + ", list=" + this.a + ']';
    }
}
