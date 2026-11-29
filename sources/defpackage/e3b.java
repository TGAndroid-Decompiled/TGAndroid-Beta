package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class e3b implements pn4, xt4, qn4 {
    public static final long e = fy.a.objectFieldOffset(e3b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public f3b[] a;
    public int b;
    public int c;
    public int d;

    public e3b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final pn4 D(int i, x11 x11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && x11Var == x11.b) || ((i == 0 || i == -3) && x11Var == x11.a)) {
            return this;
        }
        return new jj1(this, z34.a, i, x11Var, (byte) 1);
    }

    public final void a(f3b f3bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            f3bVar.getClass();
            f3bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = djd.c;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, fy2 fy2Var) {
        b(obj);
        return icc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        f3b[] f3bVarArr;
        ky5 ky5Var;
        synchronized (this) {
            Unsafe unsafe = fy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !pt5.a(objectVolatile, obj)) {
                return false;
            }
            if (pt5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                f3b[] f3bVarArr2 = this.a;
                while (true) {
                    if (f3bVarArr2 != null) {
                        for (f3b f3bVar : f3bVarArr2) {
                            if (f3bVar != null) {
                                AtomicReference atomicReference = f3bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (ky5Var = gld.b)) {
                                        ky5 ky5Var2 = gld.a;
                                        if (obj3 == ky5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, ky5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, ky5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((xb1) obj3).resumeWith(icc.a);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    synchronized (this) {
                        i = this.d;
                        if (i == i3) {
                            this.d = i3 + 1;
                            return true;
                        }
                        f3bVarArr = this.a;
                    }
                    f3bVarArr2 = f3bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object j(defpackage.qn4 r14, defpackage.fy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3b.j(qn4, fy2):java.lang.Object");
    }
}
