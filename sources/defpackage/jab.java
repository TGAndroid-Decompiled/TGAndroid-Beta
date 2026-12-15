package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class jab implements kq4, ww4, lq4 {
    public static final long e = cy.a.objectFieldOffset(jab.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public kab[] a;
    public int b;
    public int c;
    public int d;

    public jab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(kab kabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            kabVar.getClass();
            kabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = prd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return qjc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        kab[] kabVarArr;
        bl9 bl9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !gy5.a(objectVolatile, obj)) {
                return false;
            }
            if (gy5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                kab[] kabVarArr2 = this.a;
                while (true) {
                    if (kabVarArr2 != null) {
                        for (kab kabVar : kabVarArr2) {
                            if (kabVar != null) {
                                AtomicReference atomicReference = kabVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (bl9Var = htd.b)) {
                                        bl9 bl9Var2 = htd.a;
                                        if (obj3 == bl9Var2) {
                                            while (!atomicReference.compareAndSet(obj3, bl9Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, bl9Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((jc1) obj3).resumeWith(qjc.a);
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
                        kabVarArr = this.a;
                    }
                    kabVarArr2 = kabVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object g(defpackage.lq4 r14, defpackage.qz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jab.g(lq4, qz2):java.lang.Object");
    }

    @Override
    public final kq4 m(int i, g21 g21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && g21Var == g21.b) || ((i == 0 || i == -3) && g21Var == g21.a)) {
            return this;
        }
        return new vj1(this, v54.a, i, g21Var, (byte) 1);
    }
}
