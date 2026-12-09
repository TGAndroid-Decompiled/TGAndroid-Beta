package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class v8b implements wp4, gw4, xp4 {
    public static final long e = cy.a.objectFieldOffset(v8b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public w8b[] a;
    public int b;
    public int c;
    public int d;

    public v8b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final wp4 C(int i, g21 g21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && g21Var == g21.b) || ((i == 0 || i == -3) && g21Var == g21.a)) {
            return this;
        }
        return new uj1(this, g54.a, i, g21Var, (byte) 1);
    }

    public final void a(w8b w8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            w8bVar.getClass();
            w8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = qpd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, gz2 gz2Var) {
        b(obj);
        return whc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        w8b[] w8bVarArr;
        sv2 sv2Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !hx5.a(objectVolatile, obj)) {
                return false;
            }
            if (hx5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                w8b[] w8bVarArr2 = this.a;
                while (true) {
                    if (w8bVarArr2 != null) {
                        for (w8b w8bVar : w8bVarArr2) {
                            if (w8bVar != null) {
                                AtomicReference atomicReference = w8bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (sv2Var = ird.b)) {
                                        sv2 sv2Var2 = ird.a;
                                        if (obj3 == sv2Var2) {
                                            while (!atomicReference.compareAndSet(obj3, sv2Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, sv2Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((gc1) obj3).resumeWith(whc.a);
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
                        w8bVarArr = this.a;
                    }
                    w8bVarArr2 = w8bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object i(defpackage.xp4 r14, defpackage.gz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8b.i(xp4, gz2):java.lang.Object");
    }
}
