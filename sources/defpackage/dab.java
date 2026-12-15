package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class dab implements hq4, rw4, iq4 {
    public static final long e = cy.a.objectFieldOffset(dab.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public eab[] a;
    public int b;
    public int c;
    public int d;

    public dab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(eab eabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            eabVar.getClass();
            eabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = brd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return fjc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        eab[] eabVarArr;
        vk9 vk9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !by5.a(objectVolatile, obj)) {
                return false;
            }
            if (by5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                eab[] eabVarArr2 = this.a;
                while (true) {
                    if (eabVarArr2 != null) {
                        for (eab eabVar : eabVarArr2) {
                            if (eabVar != null) {
                                AtomicReference atomicReference = eabVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (vk9Var = tsd.b)) {
                                        vk9 vk9Var2 = tsd.a;
                                        if (obj3 == vk9Var2) {
                                            while (!atomicReference.compareAndSet(obj3, vk9Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, vk9Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((jc1) obj3).resumeWith(fjc.a);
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
                        eabVarArr = this.a;
                    }
                    eabVarArr2 = eabVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object g(defpackage.iq4 r14, defpackage.qz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dab.g(iq4, qz2):java.lang.Object");
    }

    @Override
    public final hq4 m(int i, g21 g21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && g21Var == g21.b) || ((i == 0 || i == -3) && g21Var == g21.a)) {
            return this;
        }
        return new vj1(this, s54.a, i, g21Var, (byte) 1);
    }
}
