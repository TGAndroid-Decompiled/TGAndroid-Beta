package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class mjb extends AnimatorListenerAdapter {
    public final byte a;
    public final dkb b;

    public mjb(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        dd8 w;
        i99 i99Var;
        byte b = this.a;
        dkb dkbVar = this.b;
        dd8 dd8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                akb akbVar = dkbVar.t0;
                sjb sjbVar = dkbVar.w;
                if (sjbVar != null) {
                    sjbVar.a(true);
                }
                dkbVar.l();
                dkbVar.J0.e();
                tl9 tl9Var = dkbVar.u1;
                if (tl9Var != null) {
                    tl9Var.b();
                    ul.D2(dkbVar.u1);
                    dkbVar.u1 = null;
                }
                ImageReceiver imageReceiver = akbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    akbVar.b = null;
                }
                ImageReceiver imageReceiver2 = akbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    akbVar.c.v0(true, true);
                }
                if (akbVar.d != null && (w = dkbVar.w()) != null && (i99Var = w.O0.d) != null) {
                    i99 i99Var2 = akbVar.d;
                    i99Var2.getClass();
                    i99Var2.c = i99Var.c;
                    i99Var2.f = i99Var.f;
                    i99Var2.b = i99Var.b;
                    i99Var2.a = System.currentTimeMillis();
                    i99Var2.c();
                }
                f40 f40Var = dkbVar.G0;
                if (f40Var != null) {
                    f40Var.m();
                }
                SurfaceView surfaceView = dkbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                dkbVar.M();
                try {
                    ul.e3(new rcb(this, (byte) 17));
                } catch (Exception unused) {
                }
                dkbVar.n0 = false;
                dkbVar.d = false;
                nc8 nc8Var = dkbVar.o1;
                if (nc8Var != null) {
                    nc8Var.run();
                    dkbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                dkbVar.I = null;
                dkbVar.a0 = 0.0f;
                dkbVar.e0 = 0.0f;
                tjb tjbVar = dkbVar.o0;
                if (tjbVar != null) {
                    dd8Var = tjbVar.getCurrentPeerView();
                }
                if (dd8Var != null) {
                    dd8Var.invalidate();
                    return;
                }
                return;
            default:
                akb akbVar2 = dkbVar.t0;
                dkbVar.V = 1.0f;
                dkbVar.l();
                dkb.x1 = false;
                sjb sjbVar2 = dkbVar.w;
                if (sjbVar2 != null) {
                    sjbVar2.a(true);
                }
                rjb rjbVar = dkbVar.s;
                if (rjbVar != null) {
                    rjbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = akbVar2.b;
                if (imageReceiver3 != null && !dkbVar.d) {
                    imageReceiver3.v0(true, true);
                    akbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = akbVar2.c;
                if (imageReceiver4 != null && !dkbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    akbVar2.c.v0(true, true);
                    akbVar2.c = null;
                }
                dd8 w2 = dkbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                ne6 ne6Var = dkbVar.B0;
                if (ne6Var != null) {
                    ne6Var.F((1.0f - dkbVar.W) * dkbVar.V);
                }
                if (dkbVar.w1) {
                    dkbVar.w1 = false;
                    dkbVar.m();
                    ul.f3(new nc8(dkbVar, (byte) 1), 30L);
                } else if (!fma.T) {
                    if (dkbVar.u1 == null && dkbVar.w != null) {
                        tl9 tl9Var2 = new tl9(dkbVar.w.getContext(), dkbVar.s);
                        dkbVar.u1 = tl9Var2;
                        tl9Var2.setAlpha(0.0f);
                        dkbVar.w.addView(dkbVar.u1);
                    }
                    tl9 tl9Var3 = dkbVar.u1;
                    if (tl9Var3 != null) {
                        tl9Var3.setOnClickListener(new mya(this, (byte) 15));
                        dkbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new wjb(this, (byte) 1)).start();
                    }
                    fma.F(true);
                }
                dkbVar.U();
                dkbVar.J0.e();
                return;
        }
    }
}
