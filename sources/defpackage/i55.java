package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class i55 implements Runnable {
    public final byte a;
    public final qj9 b;

    public i55(qj9 qj9Var, byte b) {
        this.a = b;
        this.b = qj9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                qj9Var.D(false);
                return;
            case 1:
                qj9Var.getClass();
                try {
                    bn0 bn0Var = qj9Var.D0;
                    if (bn0Var != null) {
                        bn0Var.c();
                    }
                } catch (Throwable unused) {
                }
                an.h3(qj9Var.B0);
                return;
            case 2:
                qj9Var.T = null;
                qj9Var.l();
                return;
            case 3:
                qj9Var.b0 = true;
                if ((!qj9Var.m0 && qj9Var.a0) || (qj9Var.U == null && qj9Var.V != null)) {
                    qj9Var.t();
                }
                qj9Var.l();
                return;
            case 4:
                if (!qj9Var.n0 && !qj9Var.Z && qj9Var.f() && qj9Var.S == null) {
                    qj9Var.z0 = true;
                    if (qj9.V0 == null) {
                        qj9.k();
                    }
                    bn0.A++;
                    kv3 kv3Var = qj9.V0;
                    i55 i55Var = new i55(qj9Var, (byte) 1);
                    qj9Var.S = i55Var;
                    kv3Var.postRunnable(i55Var);
                    return;
                }
                return;
            case 5:
                if (qj9Var.S != null) {
                    bn0.d();
                    qj9Var.S = null;
                }
                qj9Var.z0 = false;
                qj9Var.l();
                Runnable runnable = qj9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    qj9Var.C0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = qj9Var.e();
                    if (i == 1) {
                        if (qj9Var.W != null) {
                            createBitmap = qj9Var.W;
                            z = true;
                        } else {
                            if (qj9Var.K) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(qj9Var.b, qj9Var.c, config);
                            qj9Var.W = createBitmap;
                            z = false;
                        }
                        int x = qj9Var.x(createBitmap, z);
                        if (x == 1) {
                            qj9Var.V = createBitmap;
                            qj9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    qj9Var.I0 = 0;
                    an.h3(qj9Var.y0);
                } else if (i == 2) {
                    an.i3(qj9Var.x0, qj9Var.I0);
                    qj9Var.I0 = Math.min((Math.max(qj9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    an.h3(qj9Var.x0);
                }
                CountDownLatch countDownLatch = qj9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                qj9Var.h();
                return;
            default:
                qj9Var.start();
                return;
        }
    }
}
