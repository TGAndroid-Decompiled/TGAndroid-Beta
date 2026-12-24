package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class n55 implements Runnable {
    public final byte a;
    public final vj9 b;

    public n55(vj9 vj9Var, byte b) {
        this.a = b;
        this.b = vj9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        vj9 vj9Var = this.b;
        switch (b) {
            case 0:
                vj9Var.D(false);
                return;
            case 1:
                vj9Var.getClass();
                try {
                    fn0 fn0Var = vj9Var.D0;
                    if (fn0Var != null) {
                        fn0Var.c();
                    }
                } catch (Throwable unused) {
                }
                cn.g3(vj9Var.B0);
                return;
            case 2:
                vj9Var.T = null;
                vj9Var.l();
                return;
            case 3:
                vj9Var.b0 = true;
                if ((!vj9Var.m0 && vj9Var.a0) || (vj9Var.U == null && vj9Var.V != null)) {
                    vj9Var.t();
                }
                vj9Var.l();
                return;
            case 4:
                if (!vj9Var.n0 && !vj9Var.Z && vj9Var.f() && vj9Var.S == null) {
                    vj9Var.z0 = true;
                    if (vj9.V0 == null) {
                        vj9.k();
                    }
                    fn0.A++;
                    qv3 qv3Var = vj9.V0;
                    n55 n55Var = new n55(vj9Var, (byte) 1);
                    vj9Var.S = n55Var;
                    qv3Var.postRunnable(n55Var);
                    return;
                }
                return;
            case 5:
                if (vj9Var.S != null) {
                    fn0.d();
                    vj9Var.S = null;
                }
                vj9Var.z0 = false;
                vj9Var.l();
                Runnable runnable = vj9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    vj9Var.C0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = vj9Var.e();
                    if (i == 1) {
                        if (vj9Var.W != null) {
                            createBitmap = vj9Var.W;
                            z = true;
                        } else {
                            if (vj9Var.K) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(vj9Var.b, vj9Var.c, config);
                            vj9Var.W = createBitmap;
                            z = false;
                        }
                        int x = vj9Var.x(createBitmap, z);
                        if (x == 1) {
                            vj9Var.V = createBitmap;
                            vj9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    vj9Var.I0 = 0;
                    cn.g3(vj9Var.y0);
                } else if (i == 2) {
                    cn.h3(vj9Var.x0, vj9Var.I0);
                    vj9Var.I0 = Math.min((Math.max(vj9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    cn.g3(vj9Var.x0);
                }
                CountDownLatch countDownLatch = vj9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                vj9Var.h();
                return;
            default:
                vj9Var.start();
                return;
        }
    }
}
