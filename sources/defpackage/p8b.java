package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class p8b implements er4, xx4, fr4 {
    public static final long e = ny.a.objectFieldOffset(p8b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public q8b[] a;
    public int b;
    public int c;
    public int d;

    public p8b(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(q8b q8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            q8bVar.getClass();
            q8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = feg.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, uy2 uy2Var) {
        b(obj);
        return j4f.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        q8b[] q8bVarArr;
        lv2 lv2Var;
        synchronized (this) {
            Unsafe unsafe = ny.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !uy5.a(objectVolatile, obj)) {
                return false;
            }
            if (uy5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                q8b[] q8bVarArr2 = this.a;
                while (true) {
                    if (q8bVarArr2 != null) {
                        for (q8b q8bVar : q8bVarArr2) {
                            if (q8bVar != null) {
                                AtomicReference atomicReference = q8bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (lv2Var = ufg.b)) {
                                        lv2 lv2Var2 = ufg.a;
                                        if (obj3 == lv2Var2) {
                                            while (!atomicReference.compareAndSet(obj3, lv2Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, lv2Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((lc1) obj3).resumeWith(j4f.a);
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
                        q8bVarArr = this.a;
                    }
                    q8bVarArr2 = q8bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object f(defpackage.fr4 r14, defpackage.uy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8b.f(fr4, uy2):java.lang.Object");
    }

    @Override
    public final er4 l(int i, q21 q21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && q21Var == q21.b) || ((i == 0 || i == -3) && q21Var == q21.a)) {
            return this;
        }
        return new xj1(this, z54.a, i, q21Var, (byte) 1);
    }
}
