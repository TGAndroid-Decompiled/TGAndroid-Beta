package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class e4b implements on4, xt4, pn4 {
    public static final long e = ex.a.objectFieldOffset(e4b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public f4b[] a;
    public int b;
    public int c;
    public int d;

    public e4b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final on4 D(int i, y01 y01Var) {
        if ((((i >= 0 && i < 2) || i == -2) && y01Var == y01.b) || ((i == 0 || i == -3) && y01Var == y01.a)) {
            return this;
        }
        return new li1(this, g34.a, i, y01Var, (byte) 1);
    }

    public final void a(f4b f4bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            f4bVar.getClass();
            f4bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = zkd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, kx2 kx2Var) {
        b(obj);
        return edc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        f4b[] f4bVarArr;
        sy5 sy5Var;
        synchronized (this) {
            Unsafe unsafe = ex.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !xt5.a(objectVolatile, obj)) {
                return false;
            }
            if (xt5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                f4b[] f4bVarArr2 = this.a;
                while (true) {
                    if (f4bVarArr2 != null) {
                        for (f4b f4bVar : f4bVarArr2) {
                            if (f4bVar != null) {
                                AtomicReference atomicReference = f4bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (sy5Var = rmd.b)) {
                                        sy5 sy5Var2 = rmd.a;
                                        if (obj3 == sy5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, sy5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, sy5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((xa1) obj3).resumeWith(edc.a);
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
                        f4bVarArr = this.a;
                    }
                    f4bVarArr2 = f4bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object j(defpackage.pn4 r14, defpackage.kx2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e4b.j(pn4, kx2):java.lang.Object");
    }
}
