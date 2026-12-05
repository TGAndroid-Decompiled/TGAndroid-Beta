package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class q7b implements op4, wv4, pp4 {
    public static final long e = rx.a.objectFieldOffset(q7b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public r7b[] a;
    public int b;
    public int c;
    public int d;

    public q7b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final op4 D(int i, w11 w11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && w11Var == w11.b) || ((i == 0 || i == -3) && w11Var == w11.a)) {
            return this;
        }
        return new kj1(this, y44.a, i, w11Var, (byte) 1);
    }

    public final void a(r7b r7bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            r7bVar.getClass();
            r7bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = sod.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return vgc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        r7b[] r7bVarArr;
        ct8 ct8Var;
        synchronized (this) {
            Unsafe unsafe = rx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !yv5.a(objectVolatile, obj)) {
                return false;
            }
            if (yv5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                r7b[] r7bVarArr2 = this.a;
                while (true) {
                    if (r7bVarArr2 != null) {
                        for (r7b r7bVar : r7bVarArr2) {
                            if (r7bVar != null) {
                                AtomicReference atomicReference = r7bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (ct8Var = lqd.b)) {
                                        ct8 ct8Var2 = lqd.a;
                                        if (obj3 == ct8Var2) {
                                            while (!atomicReference.compareAndSet(obj3, ct8Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, ct8Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((wb1) obj3).resumeWith(vgc.a);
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
                        r7bVarArr = this.a;
                    }
                    r7bVarArr2 = r7bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object k(defpackage.pp4 r14, defpackage.wy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7b.k(pp4, wy2):java.lang.Object");
    }
}
