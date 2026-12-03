package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class b6b implements ep4, mv4, fp4 {
    public static final long e = qx.a.objectFieldOffset(b6b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public c6b[] a;
    public int b;
    public int c;
    public int d;

    public b6b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final ep4 D(int i, v11 v11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && v11Var == v11.b) || ((i == 0 || i == -3) && v11Var == v11.a)) {
            return this;
        }
        return new kj1(this, x44.a, i, v11Var, (byte) 1);
    }

    public final void a(c6b c6bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            c6bVar.getClass();
            c6bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = cnd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return ffc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        c6b[] c6bVarArr;
        hu5 hu5Var;
        synchronized (this) {
            Unsafe unsafe = qx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ov5.a(objectVolatile, obj)) {
                return false;
            }
            if (ov5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                c6b[] c6bVarArr2 = this.a;
                while (true) {
                    if (c6bVarArr2 != null) {
                        for (c6b c6bVar : c6bVarArr2) {
                            if (c6bVar != null) {
                                AtomicReference atomicReference = c6bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (hu5Var = vod.b)) {
                                        hu5 hu5Var2 = vod.a;
                                        if (obj3 == hu5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, hu5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, hu5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((vb1) obj3).resumeWith(ffc.a);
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
                        c6bVarArr = this.a;
                    }
                    c6bVarArr2 = c6bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object k(defpackage.fp4 r14, defpackage.wy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b6b.k(fp4, wy2):java.lang.Object");
    }
}
