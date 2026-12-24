package defpackage;

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
public final class kh1 implements z0d {
    public final byte a;
    public final Object b;
    public final Object c;

    public kh1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                ((t95) ((bb7) this.b).b).d((u95) this.c);
                return;
            case 1:
                ((ak3) this.b).b((zj3) this.c, true);
                return;
            case 2:
                sf4 sf4Var = (sf4) this.b;
                if (((qi3) this.c) == sf4Var.e) {
                    sf4Var.y++;
                    sf4Var.v();
                    return;
                }
                return;
            case 3:
                sq4 sq4Var = (sq4) this.b;
                f0c f0cVar = (f0c) this.c;
                if (sq4Var.o == null && !Objects.equals(sq4Var.z, f0cVar)) {
                    f0c f0cVar2 = sq4Var.z;
                    if (f0cVar2 != null && (f0cVar == null || !f0cVar2.a.equals(f0cVar.a))) {
                        Executor executor = sq4Var.i;
                        EGLDisplay eGLDisplay = sq4Var.d;
                        if (sq4Var.B != null) {
                            try {
                                try {
                                    qi3 qi3Var = sq4Var.s;
                                    if (qi3Var != null) {
                                        qi3Var.release();
                                        sq4Var.s = null;
                                    }
                                    q2e.m(eGLDisplay, sq4Var.e, sq4Var.f, 1, 1);
                                    q2e.l(eGLDisplay, sq4Var.B);
                                } catch (v0d e) {
                                    executor.execute(new ln4(sq4Var, e, (byte) 11));
                                } catch (w95 e2) {
                                    executor.execute(new ln4(sq4Var, e2, (byte) 10));
                                }
                            } finally {
                                sq4Var.B = null;
                            }
                        }
                    }
                    f0c f0cVar3 = sq4Var.z;
                    if (f0cVar3 == null || f0cVar == null || f0cVar3.b != f0cVar.b || f0cVar3.c != f0cVar.c || f0cVar3.d != f0cVar.d) {
                        z = true;
                    }
                    sq4Var.y = z;
                    sq4Var.z = f0cVar;
                    return;
                }
                return;
            case 4:
                dy6 dy6Var = (dy6) this.b;
                rcc rccVar = (rcc) this.c;
                ((t95) dy6Var.d).c((n95) dy6Var.c, rccVar.a, rccVar.b);
                return;
            case 5:
                cx7 cx7Var = ((y4c) this.b).e;
                cx7Var.getClass();
                int i = ((u95) this.c).a;
                q2e.j();
                fx7 fx7Var = cx7Var.a;
                SparseArray sparseArray = fx7Var.j;
                String str = ayc.a;
                if (sparseArray.indexOfKey(i) >= 0) {
                    z = true;
                }
                alf.q(z);
                dx7 dx7Var = (dx7) sparseArray.get(i);
                dx7Var.a.a(dx7Var.b);
                sparseArray.remove(i);
                fx7Var.b();
                return;
            default:
                a1d a1dVar = (a1d) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (a1dVar.e) {
                    a1dVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
