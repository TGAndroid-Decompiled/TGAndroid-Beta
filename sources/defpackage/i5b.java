package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class i5b implements mo4, uu4, no4 {
    public static final long e = dx.a.objectFieldOffset(i5b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public j5b[] a;
    public int b;
    public int c;
    public int d;

    public i5b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final mo4 D(int i, j11 j11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && j11Var == j11.b) || ((i == 0 || i == -3) && j11Var == j11.a)) {
            return this;
        }
        return new xi1(this, d44.a, i, j11Var, (byte) 1);
    }

    public final void a(j5b j5bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            j5bVar.getClass();
            j5bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = cmd.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, dy2 dy2Var) {
        b(obj);
        return jec.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        j5b[] j5bVarArr;
        yd3 yd3Var;
        synchronized (this) {
            Unsafe unsafe = dx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !vu5.a(objectVolatile, obj)) {
                return false;
            }
            if (vu5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                j5b[] j5bVarArr2 = this.a;
                while (true) {
                    if (j5bVarArr2 != null) {
                        for (j5b j5bVar : j5bVarArr2) {
                            if (j5bVar != null) {
                                AtomicReference atomicReference = j5bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (yd3Var = vnd.b)) {
                                        yd3 yd3Var2 = vnd.a;
                                        if (obj3 == yd3Var2) {
                                            while (!atomicReference.compareAndSet(obj3, yd3Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, yd3Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((jb1) obj3).resumeWith(jec.a);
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
                        j5bVarArr = this.a;
                    }
                    j5bVarArr2 = j5bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object k(defpackage.no4 r14, defpackage.dy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5b.k(no4, dy2):java.lang.Object");
    }
}
