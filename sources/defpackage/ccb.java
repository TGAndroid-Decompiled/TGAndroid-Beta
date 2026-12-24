package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class ccb implements jq4, bx4, kq4 {
    public static final long e = cy.a.objectFieldOffset(ccb.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public dcb[] a;
    public int b;
    public int c;
    public int d;

    public ccb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(dcb dcbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            dcbVar.getClass();
            dcbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = hud.c;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, nz2 nz2Var) {
        b(obj);
        return emc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        dcb[] dcbVarArr;
        kf3 kf3Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ry5.a(objectVolatile, obj)) {
                return false;
            }
            if (ry5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                dcb[] dcbVarArr2 = this.a;
                while (true) {
                    if (dcbVarArr2 != null) {
                        for (dcb dcbVar : dcbVarArr2) {
                            if (dcbVar != null) {
                                AtomicReference atomicReference = dcbVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (kf3Var = lwd.b)) {
                                        kf3 kf3Var2 = lwd.a;
                                        if (obj3 == kf3Var2) {
                                            while (!atomicReference.compareAndSet(obj3, kf3Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, kf3Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((gc1) obj3).resumeWith(emc.a);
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
                        dcbVarArr = this.a;
                    }
                    dcbVarArr2 = dcbVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object e(defpackage.kq4 r14, defpackage.nz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ccb.e(kq4, nz2):java.lang.Object");
    }

    @Override
    public final jq4 q(int i, d21 d21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && d21Var == d21.b) || ((i == 0 || i == -3) && d21Var == d21.a)) {
            return this;
        }
        return new sj1(this, t54.a, i, d21Var, (byte) 1);
    }
}
