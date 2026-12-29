package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class iab implements fr4, yx4, gr4 {
    public static final long e = ny.a.objectFieldOffset(iab.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public jab[] a;
    public int b;
    public int c;
    public int d;

    public iab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(jab jabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            jabVar.getClass();
            jabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = yhg.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return a8f.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        jab[] jabVarArr;
        mv2 mv2Var;
        synchronized (this) {
            Unsafe unsafe = ny.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !vy5.a(objectVolatile, obj)) {
                return false;
            }
            if (vy5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                jab[] jabVarArr2 = this.a;
                while (true) {
                    if (jabVarArr2 != null) {
                        for (jab jabVar : jabVarArr2) {
                            if (jabVar != null) {
                                AtomicReference atomicReference = jabVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (mv2Var = njg.b)) {
                                        mv2 mv2Var2 = njg.a;
                                        if (obj3 == mv2Var2) {
                                            while (!atomicReference.compareAndSet(obj3, mv2Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, mv2Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((mc1) obj3).resumeWith(a8f.a);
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
                        jabVarArr = this.a;
                    }
                    jabVarArr2 = jabVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object f(defpackage.gr4 r14, defpackage.wy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iab.f(gr4, wy2):java.lang.Object");
    }

    @Override
    public final fr4 l(int i, r21 r21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && r21Var == r21.b) || ((i == 0 || i == -3) && r21Var == r21.a)) {
            return this;
        }
        return new yj1(this, a64.a, i, r21Var, (byte) 1);
    }
}
