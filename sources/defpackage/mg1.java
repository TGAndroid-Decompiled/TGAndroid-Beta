package defpackage;

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
public final class mg1 implements oyc {
    public final byte a;
    public final Object b;
    public final Object c;

    public mg1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                ((k85) ((p97) this.b).b).d((l85) this.c);
                return;
            case 1:
                ((wi3) this.b).b((vi3) this.c, true);
                return;
            case 2:
                oe4 oe4Var = (oe4) this.b;
                if (((lh3) this.c) == oe4Var.e) {
                    oe4Var.y++;
                    oe4Var.w();
                    return;
                }
                return;
            case 3:
                mp4 mp4Var = (mp4) this.b;
                dyb dybVar = (dyb) this.c;
                if (mp4Var.o == null && !Objects.equals(mp4Var.z, dybVar)) {
                    dyb dybVar2 = mp4Var.z;
                    if (dybVar2 != null && (dybVar == null || !dybVar2.a.equals(dybVar.a))) {
                        Executor executor = mp4Var.i;
                        EGLDisplay eGLDisplay = mp4Var.d;
                        if (mp4Var.B != null) {
                            try {
                                try {
                                    lh3 lh3Var = mp4Var.s;
                                    if (lh3Var != null) {
                                        lh3Var.release();
                                        mp4Var.s = null;
                                    }
                                    c0e.m(eGLDisplay, mp4Var.e, mp4Var.f, 1, 1);
                                    c0e.l(eGLDisplay, mp4Var.B);
                                } catch (kyc e) {
                                    executor.execute(new hm4(mp4Var, e, (byte) 10));
                                } catch (n85 e2) {
                                    executor.execute(new hm4(mp4Var, e2, (byte) 9));
                                }
                            } finally {
                                mp4Var.B = null;
                            }
                        }
                    }
                    dyb dybVar3 = mp4Var.z;
                    if (dybVar3 == null || dybVar == null || dybVar3.b != dybVar.b || dybVar3.c != dybVar.c || dybVar3.d != dybVar.d) {
                        z = true;
                    }
                    mp4Var.y = z;
                    mp4Var.z = dybVar;
                    return;
                }
                return;
            case 4:
                sw6 sw6Var = (sw6) this.b;
                pac pacVar = (pac) this.c;
                ((k85) sw6Var.d).c((e85) sw6Var.c, pacVar.a, pacVar.b);
                return;
            case 5:
                rv7 rv7Var = ((x2c) this.b).e;
                rv7Var.getClass();
                int i = ((l85) this.c).a;
                c0e.j();
                uv7 uv7Var = rv7Var.a;
                SparseArray sparseArray = uv7Var.j;
                String str = ovc.a;
                if (sparseArray.indexOfKey(i) >= 0) {
                    z = true;
                }
                nif.q(z);
                sv7 sv7Var = (sv7) sparseArray.get(i);
                sv7Var.a.a(sv7Var.b);
                sparseArray.remove(i);
                uv7Var.b();
                return;
            default:
                pyc pycVar = (pyc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (pycVar.e) {
                    pycVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
