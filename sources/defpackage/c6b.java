package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class c6b implements fp4, nv4, gp4 {
    public static final long e = qx.a.objectFieldOffset(c6b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public d6b[] a;
    public int b;
    public int c;
    public int d;

    public c6b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final fp4 D(int i, v11 v11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && v11Var == v11.b) || ((i == 0 || i == -3) && v11Var == v11.a)) {
            return this;
        }
        return new kj1(this, x44.a, i, v11Var, (byte) 1);
    }

    public final void a(d6b d6bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            d6bVar.getClass();
            d6bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = dnd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return gfc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        d6b[] d6bVarArr;
        iu5 iu5Var;
        synchronized (this) {
            Unsafe unsafe = qx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !pv5.a(objectVolatile, obj)) {
                return false;
            }
            if (pv5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                d6b[] d6bVarArr2 = this.a;
                while (true) {
                    if (d6bVarArr2 != null) {
                        for (d6b d6bVar : d6bVarArr2) {
                            if (d6bVar != null) {
                                AtomicReference atomicReference = d6bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (iu5Var = wod.b)) {
                                        iu5 iu5Var2 = wod.a;
                                        if (obj3 == iu5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, iu5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, iu5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((vb1) obj3).resumeWith(gfc.a);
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
                        d6bVarArr = this.a;
                    }
                    d6bVarArr2 = d6bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object k(defpackage.gp4 r14, defpackage.wy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c6b.k(gp4, wy2):java.lang.Object");
    }
}
