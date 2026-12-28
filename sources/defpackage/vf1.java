package defpackage;

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
public final class vf1 implements paf {
    public final byte a;
    public final Object b;
    public final Object c;

    public vf1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                ((l55) ((w37) this.b).b).d((m55) this.c);
                return;
            case 1:
                ((wg3) this.b).b((vg3) this.c, true);
                return;
            case 2:
                vb4 vb4Var = (vb4) this.b;
                if (((mf3) this.c) == vb4Var.e) {
                    vb4Var.y++;
                    vb4Var.v();
                    return;
                }
                return;
            case 3:
                pm4 pm4Var = (pm4) this.b;
                aob aobVar = (aob) this.c;
                if (pm4Var.o == null && !Objects.equals(pm4Var.z, aobVar)) {
                    aob aobVar2 = pm4Var.z;
                    if (aobVar2 != null && (aobVar == null || !aobVar2.a.equals(aobVar.a))) {
                        Executor executor = pm4Var.i;
                        EGLDisplay eGLDisplay = pm4Var.d;
                        if (pm4Var.B != null) {
                            try {
                                try {
                                    try {
                                        mf3 mf3Var = pm4Var.s;
                                        if (mf3Var != null) {
                                            mf3Var.release();
                                            pm4Var.s = null;
                                        }
                                        ncg.m(eGLDisplay, pm4Var.e, pm4Var.f, 1, 1);
                                        ncg.l(eGLDisplay, pm4Var.B);
                                    } catch (laf e) {
                                        executor.execute(new mj4(pm4Var, e, (byte) 11));
                                    }
                                } catch (o55 e2) {
                                    executor.execute(new mj4(pm4Var, e2, (byte) 10));
                                }
                            } finally {
                                pm4Var.B = null;
                            }
                        }
                    }
                    aob aobVar3 = pm4Var.z;
                    if (aobVar3 == null || aobVar == null || aobVar3.b != aobVar.b || aobVar3.c != aobVar.c || aobVar3.d != aobVar.d) {
                        z = true;
                    }
                    pm4Var.y = z;
                    pm4Var.z = aobVar;
                    return;
                }
                return;
            case 4:
                gxe gxeVar = (gxe) this.b;
                xme xmeVar = (xme) this.c;
                ((l55) gxeVar.d).c((f55) gxeVar.c, xmeVar.a, xmeVar.b);
                return;
            case 5:
                up7 up7Var = ((pfe) this.b).e;
                up7Var.getClass();
                int i = ((m55) this.c).a;
                ncg.j();
                xp7 xp7Var = up7Var.a;
                SparseArray sparseArray = xp7Var.j;
                String str = t7f.a;
                if (sparseArray.indexOfKey(i) >= 0) {
                    z = true;
                }
                evh.q(z);
                vp7 vp7Var = (vp7) sparseArray.get(i);
                vp7Var.a.a(vp7Var.b);
                sparseArray.remove(i);
                xp7Var.b();
                return;
            default:
                qaf qafVar = (qaf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (qafVar.e) {
                    qafVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
