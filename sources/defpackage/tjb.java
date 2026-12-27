package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class tjb implements cv4, x15, dv4 {
    public static final long e = cz.a.objectFieldOffset(tjb.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public ujb[] a;
    public int b;
    public int c;
    public int d;

    public tjb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(ujb ujbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            ujbVar.getClass();
            ujbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = wnf.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, p13 p13Var) {
        b(obj);
        return rde.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        ujb[] ujbVarArr;
        dy2 dy2Var;
        synchronized (this) {
            Unsafe unsafe = cz.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !i46.a(objectVolatile, obj)) {
                return false;
            }
            if (i46.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                ujb[] ujbVarArr2 = this.a;
                while (true) {
                    if (ujbVarArr2 != null) {
                        for (ujb ujbVar : ujbVarArr2) {
                            if (ujbVar != null) {
                                AtomicReference atomicReference = ujbVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (dy2Var = npf.b)) {
                                        dy2 dy2Var2 = npf.a;
                                        if (obj3 == dy2Var2) {
                                            while (!atomicReference.compareAndSet(obj3, dy2Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, dy2Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((td1) obj3).resumeWith(rde.a);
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
                        ujbVarArr = this.a;
                    }
                    ujbVarArr2 = ujbVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object f(defpackage.dv4 r14, defpackage.p13 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tjb.f(dv4, p13):java.lang.Object");
    }

    @Override
    public final cv4 n(int i, s31 s31Var) {
        if ((((i >= 0 && i < 2) || i == -2) && s31Var == s31.b) || ((i == 0 || i == -3) && s31Var == s31.a)) {
            return this;
        }
        return new il1(this, p94.a, i, s31Var, (byte) 1);
    }
}
