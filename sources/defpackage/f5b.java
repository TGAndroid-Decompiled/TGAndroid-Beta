package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class f5b implements lo4, tu4, mo4 {
    public static final long e = dx.a.objectFieldOffset(f5b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public g5b[] a;
    public int b;
    public int c;
    public int d;

    public f5b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final lo4 D(int i, j11 j11Var) {
        if ((((i >= 0 && i < 2) || i == -2) && j11Var == j11.b) || ((i == 0 || i == -3) && j11Var == j11.a)) {
            return this;
        }
        return new xi1(this, c44.a, i, j11Var, (byte) 1);
    }

    public final void a(g5b g5bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            g5bVar.getClass();
            g5bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = zld.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, dy2 dy2Var) {
        b(obj);
        return gec.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        g5b[] g5bVarArr;
        yd3 yd3Var;
        synchronized (this) {
            Unsafe unsafe = dx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !uu5.a(objectVolatile, obj)) {
                return false;
            }
            if (uu5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                g5b[] g5bVarArr2 = this.a;
                while (true) {
                    if (g5bVarArr2 != null) {
                        for (g5b g5bVar : g5bVarArr2) {
                            if (g5bVar != null) {
                                AtomicReference atomicReference = g5bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (yd3Var = snd.b)) {
                                        yd3 yd3Var2 = snd.a;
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
                                            ((jb1) obj3).resumeWith(gec.a);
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
                        g5bVarArr = this.a;
                    }
                    g5bVarArr2 = g5bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object k(defpackage.mo4 r14, defpackage.dy2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f5b.k(mo4, dy2):java.lang.Object");
    }
}
