package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class q8b implements up4, ew4, vp4 {
    public static final long e = ay.a.objectFieldOffset(q8b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public r8b[] a;
    public int b;
    public int c;
    public int d;

    public q8b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final up4 C(int i, g21 g21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && g21Var == g21.b) || ((i == 0 || i == -3) && g21Var == g21.a)) {
            return this;
        }
        return new sj1(this, e54.a, i, g21Var, (byte) 1);
    }

    public final void a(r8b r8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            r8bVar.getClass();
            r8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = jpd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, dz2 dz2Var) {
        b(obj);
        return mhc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        r8b[] r8bVarArr;
        qv2 qv2Var;
        synchronized (this) {
            Unsafe unsafe = ay.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !fx5.a(objectVolatile, obj)) {
                return false;
            }
            if (fx5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                r8b[] r8bVarArr2 = this.a;
                while (true) {
                    if (r8bVarArr2 != null) {
                        for (r8b r8bVar : r8bVarArr2) {
                            if (r8bVar != null) {
                                AtomicReference atomicReference = r8bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (qv2Var = brd.b)) {
                                        qv2 qv2Var2 = brd.a;
                                        if (obj3 == qv2Var2) {
                                            while (!atomicReference.compareAndSet(obj3, qv2Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, qv2Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((gc1) obj3).resumeWith(mhc.a);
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
                        r8bVarArr = this.a;
                    }
                    r8bVarArr2 = r8bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object i(defpackage.vp4 r14, defpackage.dz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q8b.i(vp4, dz2):java.lang.Object");
    }
}
