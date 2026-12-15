package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class gab implements jq4, tw4, kq4 {
    public static final long e = cy.a.objectFieldOffset(gab.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public hab[] a;
    public int b;
    public int c;
    public int d;

    public gab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(hab habVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            habVar.getClass();
            habVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = lrd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return mjc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        hab[] habVarArr;
        yk9 yk9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !dy5.a(objectVolatile, obj)) {
                return false;
            }
            if (dy5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                hab[] habVarArr2 = this.a;
                while (true) {
                    if (habVarArr2 != null) {
                        for (hab habVar : habVarArr2) {
                            if (habVar != null) {
                                AtomicReference atomicReference = habVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (yk9Var = dtd.b)) {
                                        yk9 yk9Var2 = dtd.a;
                                        if (obj3 == yk9Var2) {
                                            while (!atomicReference.compareAndSet(obj3, yk9Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, yk9Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((jc1) obj3).resumeWith(mjc.a);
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
                        habVarArr = this.a;
                    }
                    habVarArr2 = habVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object g(defpackage.kq4 r14, defpackage.qz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gab.g(kq4, qz2):java.lang.Object");
    }

    @Override
    public final jq4 m(int i, g21 g21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && g21Var == g21.b) || ((i == 0 || i == -3) && g21Var == g21.a)) {
            return this;
        }
        return new vj1(this, u54.a, i, g21Var, (byte) 1);
    }
}
