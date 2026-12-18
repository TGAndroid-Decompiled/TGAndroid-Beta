package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class cib implements du4, y05, eu4 {
    public static final long e = ey.a.objectFieldOffset(cib.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public dib[] a;
    public int b;
    public int c;
    public int d;

    public cib(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(dib dibVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            dibVar.getClass();
            dibVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = x1e.a;
        }
        e(null, obj);
    }

    @Override
    public final Object c(Object obj, v03 v03Var) {
        b(obj);
        return fsc.a;
    }

    @Override
    public final java.lang.Object d(defpackage.eu4 r14, defpackage.v03 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cib.d(eu4, v03):java.lang.Object");
    }

    public final boolean e(Object obj, Object obj2) {
        int i;
        dib[] dibVarArr;
        cv3 cv3Var;
        synchronized (this) {
            Unsafe unsafe = ey.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !j36.a(objectVolatile, obj)) {
                return false;
            }
            if (j36.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                dib[] dibVarArr2 = this.a;
                while (true) {
                    if (dibVarArr2 != null) {
                        for (dib dibVar : dibVarArr2) {
                            if (dibVar != null) {
                                AtomicReference atomicReference = dibVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (cv3Var = o3e.b)) {
                                        cv3 cv3Var2 = o3e.a;
                                        if (obj3 == cv3Var2) {
                                            while (!atomicReference.compareAndSet(obj3, cv3Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, cv3Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((ad1) obj3).resumeWith(fsc.a);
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
                        dibVarArr = this.a;
                    }
                    dibVarArr2 = dibVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final du4 o(int i, y21 y21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && y21Var == y21.b) || ((i == 0 || i == -3) && y21Var == y21.a)) {
            return this;
        }
        return new pk1(this, o84.a, i, y21Var, (byte) 1);
    }
}
