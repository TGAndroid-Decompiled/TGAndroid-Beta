package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class dkb extends AnimatorListenerAdapter {
    public final byte a;
    public final ukb b;

    public dkb(ukb ukbVar, byte b) {
        this.a = b;
        this.b = ukbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zd8 w;
        ea9 ea9Var;
        byte b = this.a;
        ukb ukbVar = this.b;
        zd8 zd8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rkb rkbVar = ukbVar.t0;
                jkb jkbVar = ukbVar.w;
                if (jkbVar != null) {
                    jkbVar.a(true);
                }
                ukbVar.l();
                ukbVar.J0.e();
                fm9 fm9Var = ukbVar.u1;
                if (fm9Var != null) {
                    fm9Var.b();
                    am.E2(ukbVar.u1);
                    ukbVar.u1 = null;
                }
                ImageReceiver imageReceiver = rkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    rkbVar.b = null;
                }
                ImageReceiver imageReceiver2 = rkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    rkbVar.c.v0(true, true);
                }
                if (rkbVar.d != null && (w = ukbVar.w()) != null && (ea9Var = w.O0.d) != null) {
                    ea9 ea9Var2 = rkbVar.d;
                    ea9Var2.getClass();
                    ea9Var2.c = ea9Var.c;
                    ea9Var2.f = ea9Var.f;
                    ea9Var2.b = ea9Var.b;
                    ea9Var2.a = System.currentTimeMillis();
                    ea9Var2.c();
                }
                k40 k40Var = ukbVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = ukbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                ukbVar.M();
                try {
                    am.f3(new lab(this, (byte) 21));
                } catch (Exception unused) {
                }
                ukbVar.n0 = false;
                ukbVar.d = false;
                id8 id8Var = ukbVar.o1;
                if (id8Var != null) {
                    id8Var.run();
                    ukbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                ukbVar.I = null;
                ukbVar.a0 = 0.0f;
                ukbVar.e0 = 0.0f;
                kkb kkbVar = ukbVar.o0;
                if (kkbVar != null) {
                    zd8Var = kkbVar.getCurrentPeerView();
                }
                if (zd8Var != null) {
                    zd8Var.invalidate();
                    return;
                }
                return;
            default:
                rkb rkbVar2 = ukbVar.t0;
                ukbVar.V = 1.0f;
                ukbVar.l();
                ukb.x1 = false;
                jkb jkbVar2 = ukbVar.w;
                if (jkbVar2 != null) {
                    jkbVar2.a(true);
                }
                ikb ikbVar = ukbVar.s;
                if (ikbVar != null) {
                    ikbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = rkbVar2.b;
                if (imageReceiver3 != null && !ukbVar.d) {
                    imageReceiver3.v0(true, true);
                    rkbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = rkbVar2.c;
                if (imageReceiver4 != null && !ukbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    rkbVar2.c.v0(true, true);
                    rkbVar2.c = null;
                }
                zd8 w2 = ukbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                rf6 rf6Var = ukbVar.B0;
                if (rf6Var != null) {
                    rf6Var.F((1.0f - ukbVar.W) * ukbVar.V);
                }
                if (ukbVar.w1) {
                    ukbVar.w1 = false;
                    ukbVar.m();
                    am.g3(new id8(ukbVar, (byte) 1), 30L);
                } else if (!uma.T) {
                    if (ukbVar.u1 == null && ukbVar.w != null) {
                        fm9 fm9Var2 = new fm9(ukbVar.w.getContext(), ukbVar.s);
                        ukbVar.u1 = fm9Var2;
                        fm9Var2.setAlpha(0.0f);
                        ukbVar.w.addView(ukbVar.u1);
                    }
                    fm9 fm9Var3 = ukbVar.u1;
                    if (fm9Var3 != null) {
                        fm9Var3.setOnClickListener(new opa(this, (byte) 20));
                        ukbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new nkb(this, (byte) 1)).start();
                    }
                    uma.F(true);
                }
                ukbVar.U();
                ukbVar.J0.e();
                return;
        }
    }
}
