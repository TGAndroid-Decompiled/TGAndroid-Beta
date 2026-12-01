package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class nl1 implements Runnable {
    public final byte a;
    public final o69 b;

    public nl1(o69 o69Var, byte b) {
        this.a = b;
        this.b = o69Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        o69 o69Var = this.b;
        switch (b) {
            case 0:
                o69Var.C(false);
                return;
            case 1:
                o69Var.getClass();
                try {
                    pk0 pk0Var = o69Var.C0;
                    if (pk0Var != null) {
                        pk0Var.b();
                    }
                } catch (Throwable unused) {
                }
                gl.d3(o69Var.A0);
                return;
            case 2:
                o69Var.Q = null;
                o69Var.k();
                return;
            case 3:
                o69Var.Y = true;
                if ((!o69Var.l0 && o69Var.X) || (o69Var.R == null && o69Var.S != null)) {
                    o69Var.s();
                }
                o69Var.k();
                return;
            case 4:
                if (!o69Var.m0 && !o69Var.W && o69Var.f() && o69Var.P == null) {
                    o69Var.y0 = true;
                    if (o69.U0 == null) {
                        o69.U0 = new aq3("cache generator queue", true);
                    }
                    pk0.A++;
                    aq3 aq3Var = o69.U0;
                    nl1 nl1Var = new nl1(o69Var, (byte) 1);
                    o69Var.P = nl1Var;
                    aq3Var.postRunnable(nl1Var);
                    return;
                }
                return;
            case 5:
                if (o69Var.P != null) {
                    pk0.c();
                    o69Var.P = null;
                }
                o69Var.y0 = false;
                o69Var.k();
                Runnable runnable = o69Var.B0;
                if (runnable != null) {
                    runnable.run();
                    o69Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = o69Var.e();
                    if (i == 1) {
                        if (o69Var.T != null) {
                            createBitmap = o69Var.T;
                            z = true;
                        } else {
                            if (o69Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(o69Var.b, o69Var.c, config);
                            o69Var.T = createBitmap;
                            z = false;
                        }
                        int w = o69Var.w(createBitmap, z);
                        if (w == 1) {
                            o69Var.S = createBitmap;
                            o69Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    o69Var.H0 = 0;
                    gl.d3(o69Var.x0);
                } else if (i == 2) {
                    gl.e3(o69Var.w0, o69Var.H0);
                    o69Var.H0 = Math.min((Math.max(o69Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    gl.d3(o69Var.w0);
                }
                CountDownLatch countDownLatch = o69Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                o69Var.h();
                return;
            default:
                o69Var.start();
                return;
        }
    }
}
