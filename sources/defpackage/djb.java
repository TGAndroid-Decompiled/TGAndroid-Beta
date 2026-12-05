package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class djb extends AnimatorListenerAdapter {
    public final byte a;
    public final ujb b;

    public djb(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wc8 x;
        z89 z89Var;
        byte b = this.a;
        ujb ujbVar = this.b;
        wc8 wc8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rjb rjbVar = ujbVar.t0;
                jjb jjbVar = ujbVar.w;
                if (jjbVar != null) {
                    jjbVar.a(true);
                }
                ujbVar.l();
                ujbVar.J0.e();
                il9 il9Var = ujbVar.u1;
                if (il9Var != null) {
                    il9Var.b();
                    pl.D2(ujbVar.u1);
                    ujbVar.u1 = null;
                }
                ImageReceiver imageReceiver = rjbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    rjbVar.b = null;
                }
                ImageReceiver imageReceiver2 = rjbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    rjbVar.c.v0(true, true);
                }
                if (rjbVar.d != null && (x = ujbVar.x()) != null && (z89Var = x.i1.d) != null) {
                    z89 z89Var2 = rjbVar.d;
                    z89Var2.getClass();
                    z89Var2.c = z89Var.c;
                    z89Var2.f = z89Var.f;
                    z89Var2.b = z89Var.b;
                    z89Var2.a = System.currentTimeMillis();
                    z89Var2.c();
                }
                a40 a40Var = ujbVar.G0;
                if (a40Var != null) {
                    a40Var.m();
                }
                SurfaceView surfaceView = ujbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                ujbVar.M();
                try {
                    pl.e3(new icb(this, (byte) 17));
                } catch (Exception unused) {
                }
                ujbVar.n0 = false;
                ujbVar.d = false;
                gc8 gc8Var = ujbVar.o1;
                if (gc8Var != null) {
                    gc8Var.run();
                    ujbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                ujbVar.I = null;
                ujbVar.a0 = 0.0f;
                ujbVar.e0 = 0.0f;
                kjb kjbVar = ujbVar.o0;
                if (kjbVar != null) {
                    wc8Var = kjbVar.getCurrentPeerView();
                }
                if (wc8Var != null) {
                    wc8Var.invalidate();
                    return;
                }
                return;
            default:
                rjb rjbVar2 = ujbVar.t0;
                ujbVar.V = 1.0f;
                ujbVar.l();
                ujb.x1 = false;
                jjb jjbVar2 = ujbVar.w;
                if (jjbVar2 != null) {
                    jjbVar2.a(true);
                }
                ijb ijbVar = ujbVar.s;
                if (ijbVar != null) {
                    ijbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = rjbVar2.b;
                if (imageReceiver3 != null && !ujbVar.d) {
                    imageReceiver3.v0(true, true);
                    rjbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = rjbVar2.c;
                if (imageReceiver4 != null && !ujbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    rjbVar2.c.v0(true, true);
                    rjbVar2.c = null;
                }
                wc8 x2 = ujbVar.x();
                if (x2 != null) {
                    x2.e1(false);
                }
                ie6 ie6Var = ujbVar.B0;
                if (ie6Var != null) {
                    ie6Var.F((1.0f - ujbVar.W) * ujbVar.V);
                }
                if (ujbVar.w1) {
                    ujbVar.w1 = false;
                    ujbVar.m();
                    pl.f3(new gc8(ujbVar, (byte) 1), 30L);
                } else if (!tla.S) {
                    if (ujbVar.u1 == null && ujbVar.w != null) {
                        il9 il9Var2 = new il9(ujbVar.w.getContext(), ujbVar.s);
                        ujbVar.u1 = il9Var2;
                        il9Var2.setAlpha(0.0f);
                        ujbVar.w.addView(ujbVar.u1);
                    }
                    il9 il9Var3 = ujbVar.u1;
                    if (il9Var3 != null) {
                        il9Var3.setOnClickListener(new dya(this, (byte) 15));
                        ujbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new njb(this, (byte) 1)).start();
                    }
                    tla.F(true);
                }
                ujbVar.U();
                ujbVar.J0.e();
                return;
        }
    }
}
