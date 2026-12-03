package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class c6b implements gp4, ov4, hp4 {
    public static final long e = rx.a.objectFieldOffset(c6b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public d6b[] a;
    public int b;
    public int c;
    public int d;

    public c6b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final gp4 D(int i, w11 w11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && w11Var == w11.b) || ((i == 0 || i == -3) && w11Var == w11.a)) {
            return this;
        }
        return new lj1(this, y44.a, i, w11Var, (byte) 1);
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
            obj = cnd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, xy2 xy2Var) {
        b(obj);
        return gfc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        d6b[] d6bVarArr;
        ju5 ju5Var;
        synchronized (this) {
            Unsafe unsafe = rx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !qv5.a(objectVolatile, obj)) {
                return false;
            }
            if (qv5.a(objectVolatile, obj2)) {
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
                                    if (obj3 != null && obj3 != (ju5Var = vod.b)) {
                                        ju5 ju5Var2 = vod.a;
                                        if (obj3 == ju5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, ju5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, ju5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((wb1) obj3).resumeWith(gfc.a);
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
    public final java.lang.Object k(defpackage.hp4 r14, defpackage.xy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c6b.k(hp4, xy2):java.lang.Object");
    }
}
