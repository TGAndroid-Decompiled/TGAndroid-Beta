package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class k3b implements to4, iv4, uo4 {
    public static final long e = jy.a.objectFieldOffset(k3b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public l3b[] a;
    public int b;
    public int c;
    public int d;

    public k3b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final to4 A(int i, f21 f21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && f21Var == f21.b) || ((i == 0 || i == -3) && f21Var == f21.a)) {
            return this;
        }
        return new hj1(this, c44.a, i, f21Var, (byte) 1);
    }

    public final void a(l3b l3bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            l3bVar.getClass();
            l3bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = opg.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, hx2 hx2Var) {
        b(obj);
        return fgf.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        l3b[] l3bVarArr;
        xt2 xt2Var;
        synchronized (this) {
            Unsafe unsafe = jy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !lv5.a(objectVolatile, obj)) {
                return false;
            }
            if (lv5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                l3b[] l3bVarArr2 = this.a;
                while (true) {
                    if (l3bVarArr2 != null) {
                        for (l3b l3bVar : l3bVarArr2) {
                            if (l3bVar != null) {
                                AtomicReference atomicReference = l3bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (xt2Var = frg.b)) {
                                        xt2 xt2Var2 = frg.a;
                                        if (obj3 == xt2Var2) {
                                            while (!atomicReference.compareAndSet(obj3, xt2Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, xt2Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((xb1) obj3).resumeWith(fgf.a);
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
                        l3bVarArr = this.a;
                    }
                    l3bVarArr2 = l3bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object o(defpackage.uo4 r14, defpackage.hx2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3b.o(uo4, hx2):java.lang.Object");
    }
}
