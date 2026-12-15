package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class plb extends AnimatorListenerAdapter {
    public final byte a;
    public final gmb b;

    public plb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bf8 w;
        fb9 fb9Var;
        byte b = this.a;
        gmb gmbVar = this.b;
        bf8 bf8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dmb dmbVar = gmbVar.t0;
                vlb vlbVar = gmbVar.w;
                if (vlbVar != null) {
                    vlbVar.a(true);
                }
                gmbVar.l();
                gmbVar.J0.e();
                jn9 jn9Var = gmbVar.u1;
                if (jn9Var != null) {
                    jn9Var.b();
                    bm.E2(gmbVar.u1);
                    gmbVar.u1 = null;
                }
                ImageReceiver imageReceiver = dmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    dmbVar.b = null;
                }
                ImageReceiver imageReceiver2 = dmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    dmbVar.c.v0(true, true);
                }
                if (dmbVar.d != null && (w = gmbVar.w()) != null && (fb9Var = w.P0.d) != null) {
                    fb9 fb9Var2 = dmbVar.d;
                    fb9Var2.getClass();
                    fb9Var2.c = fb9Var.c;
                    fb9Var2.f = fb9Var.f;
                    fb9Var2.b = fb9Var.b;
                    fb9Var2.a = System.currentTimeMillis();
                    fb9Var2.c();
                }
                k40 k40Var = gmbVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = gmbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                gmbVar.M();
                try {
                    bm.f3(new u8b(this, (byte) 24));
                } catch (Exception unused) {
                }
                gmbVar.n0 = false;
                gmbVar.d = false;
                ke8 ke8Var = gmbVar.o1;
                if (ke8Var != null) {
                    ke8Var.run();
                    gmbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                gmbVar.I = null;
                gmbVar.a0 = 0.0f;
                gmbVar.e0 = 0.0f;
                wlb wlbVar = gmbVar.o0;
                if (wlbVar != null) {
                    bf8Var = wlbVar.getCurrentPeerView();
                }
                if (bf8Var != null) {
                    bf8Var.invalidate();
                    return;
                }
                return;
            default:
                dmb dmbVar2 = gmbVar.t0;
                gmbVar.V = 1.0f;
                gmbVar.l();
                gmb.x1 = false;
                vlb vlbVar2 = gmbVar.w;
                if (vlbVar2 != null) {
                    vlbVar2.a(true);
                }
                ulb ulbVar = gmbVar.s;
                if (ulbVar != null) {
                    ulbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = dmbVar2.b;
                if (imageReceiver3 != null && !gmbVar.d) {
                    imageReceiver3.v0(true, true);
                    dmbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = dmbVar2.c;
                if (imageReceiver4 != null && !gmbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    dmbVar2.c.v0(true, true);
                    dmbVar2.c = null;
                }
                bf8 w2 = gmbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                ng6 ng6Var = gmbVar.B0;
                if (ng6Var != null) {
                    ng6Var.F((1.0f - gmbVar.W) * gmbVar.V);
                }
                if (gmbVar.w1) {
                    gmbVar.w1 = false;
                    gmbVar.m();
                    bm.g3(new ke8(gmbVar, (byte) 1), 30L);
                } else if (!doa.T) {
                    if (gmbVar.u1 == null && gmbVar.w != null) {
                        jn9 jn9Var2 = new jn9(gmbVar.w.getContext(), gmbVar.s);
                        gmbVar.u1 = jn9Var2;
                        jn9Var2.setAlpha(0.0f);
                        gmbVar.w.addView(gmbVar.u1);
                    }
                    jn9 jn9Var3 = gmbVar.u1;
                    if (jn9Var3 != null) {
                        jn9Var3.setOnClickListener(new jra(this, (byte) 19));
                        gmbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new zlb(this, (byte) 1)).start();
                    }
                    doa.F(true);
                }
                gmbVar.U();
                gmbVar.J0.e();
                return;
        }
    }
}
