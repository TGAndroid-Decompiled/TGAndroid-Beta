package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class bjb implements gv4, b25, hv4 {
    public static final long e = ez.a.objectFieldOffset(bjb.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public cjb[] a;
    public int b;
    public int c;
    public int d;

    public bjb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(cjb cjbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            cjbVar.getClass();
            cjbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = g3e.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, v13 v13Var) {
        b(obj);
        return etc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        cjb[] cjbVarArr;
        a36 a36Var;
        synchronized (this) {
            Unsafe unsafe = ez.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !n46.a(objectVolatile, obj)) {
                return false;
            }
            if (n46.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                cjb[] cjbVarArr2 = this.a;
                while (true) {
                    if (cjbVarArr2 != null) {
                        for (cjb cjbVar : cjbVarArr2) {
                            if (cjbVar != null) {
                                AtomicReference atomicReference = cjbVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (a36Var = x4e.b)) {
                                        a36 a36Var2 = x4e.a;
                                        if (obj3 == a36Var2) {
                                            while (!atomicReference.compareAndSet(obj3, a36Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, a36Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((xd1) obj3).resumeWith(etc.a);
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
                        cjbVarArr = this.a;
                    }
                    cjbVarArr2 = cjbVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object e(defpackage.hv4 r14, defpackage.v13 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.e(hv4, v13):java.lang.Object");
    }

    @Override
    public final gv4 l(int i, w31 w31Var) {
        if ((((i >= 0 && i < 2) || i == -2) && w31Var == w31.b) || ((i == 0 || i == -3) && w31Var == w31.a)) {
            return this;
        }
        return new ml1(this, t94.a, i, w31Var, (byte) 1);
    }
}
