package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class akb implements iv4, d25, jv4 {
    public static final long e = ez.a.objectFieldOffset(akb.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public bkb[] a;
    public int b;
    public int c;
    public int d;

    public akb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(bkb bkbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            bkbVar.getClass();
            bkbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = l4e.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, x13 x13Var) {
        b(obj);
        return nuc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        bkb[] bkbVarArr;
        e36 e36Var;
        synchronized (this) {
            Unsafe unsafe = ez.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !q46.a(objectVolatile, obj)) {
                return false;
            }
            if (q46.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                bkb[] bkbVarArr2 = this.a;
                while (true) {
                    if (bkbVarArr2 != null) {
                        for (bkb bkbVar : bkbVarArr2) {
                            if (bkbVar != null) {
                                AtomicReference atomicReference = bkbVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (e36Var = d6e.b)) {
                                        e36 e36Var2 = d6e.a;
                                        if (obj3 == e36Var2) {
                                            while (!atomicReference.compareAndSet(obj3, e36Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, e36Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((zd1) obj3).resumeWith(nuc.a);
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
                        bkbVarArr = this.a;
                    }
                    bkbVarArr2 = bkbVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object e(defpackage.jv4 r14, defpackage.x13 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.akb.e(jv4, x13):java.lang.Object");
    }

    @Override
    public final iv4 l(int i, y31 y31Var) {
        if ((((i >= 0 && i < 2) || i == -2) && y31Var == y31.b) || ((i == 0 || i == -3) && y31Var == y31.a)) {
            return this;
        }
        return new ol1(this, v94.a, i, y31Var, (byte) 1);
    }
}
