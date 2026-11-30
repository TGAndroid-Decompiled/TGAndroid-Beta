package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class sfb extends AnimatorListenerAdapter {
    public final byte a;
    public final jgb b;

    public sfb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        t98 w;
        u59 u59Var;
        byte b = this.a;
        jgb jgbVar = this.b;
        t98 t98Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ggb ggbVar = jgbVar.t0;
                yfb yfbVar = jgbVar.w;
                if (yfbVar != null) {
                    yfbVar.a(true);
                }
                jgbVar.l();
                jgbVar.J0.e();
                ii9 ii9Var = jgbVar.u1;
                if (ii9Var != null) {
                    ii9Var.b();
                    hl.C2(jgbVar.u1);
                    jgbVar.u1 = null;
                }
                ImageReceiver imageReceiver = ggbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    ggbVar.b = null;
                }
                ImageReceiver imageReceiver2 = ggbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    ggbVar.c.v0(true, true);
                }
                if (ggbVar.d != null && (w = jgbVar.w()) != null && (u59Var = w.e1.d) != null) {
                    u59 u59Var2 = ggbVar.d;
                    u59Var2.getClass();
                    u59Var2.c = u59Var.c;
                    u59Var2.f = u59Var.f;
                    u59Var2.b = u59Var.b;
                    u59Var2.a = System.currentTimeMillis();
                    u59Var2.c();
                }
                c30 c30Var = jgbVar.G0;
                if (c30Var != null) {
                    c30Var.m();
                }
                SurfaceView surfaceView = jgbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                jgbVar.M();
                try {
                    hl.d3(new qbb(this, (byte) 9));
                } catch (Exception unused) {
                }
                jgbVar.n0 = false;
                jgbVar.d = false;
                c98 c98Var = jgbVar.o1;
                if (c98Var != null) {
                    c98Var.run();
                    jgbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                jgbVar.I = null;
                jgbVar.a0 = 0.0f;
                jgbVar.e0 = 0.0f;
                zfb zfbVar = jgbVar.o0;
                if (zfbVar != null) {
                    t98Var = zfbVar.getCurrentPeerView();
                }
                if (t98Var != null) {
                    t98Var.invalidate();
                    return;
                }
                return;
            default:
                ggb ggbVar2 = jgbVar.t0;
                jgbVar.V = 1.0f;
                jgbVar.l();
                jgb.x1 = false;
                yfb yfbVar2 = jgbVar.w;
                if (yfbVar2 != null) {
                    yfbVar2.a(true);
                }
                xfb xfbVar = jgbVar.s;
                if (xfbVar != null) {
                    xfbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = ggbVar2.b;
                if (imageReceiver3 != null && !jgbVar.d) {
                    imageReceiver3.v0(true, true);
                    ggbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = ggbVar2.c;
                if (imageReceiver4 != null && !jgbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    ggbVar2.c.v0(true, true);
                    ggbVar2.c = null;
                }
                t98 w2 = jgbVar.w();
                if (w2 != null) {
                    w2.c1(false);
                }
                fc6 fc6Var = jgbVar.B0;
                if (fc6Var != null) {
                    fc6Var.F((1.0f - jgbVar.W) * jgbVar.V);
                }
                if (jgbVar.w1) {
                    jgbVar.w1 = false;
                    jgbVar.m();
                    hl.e3(new c98(jgbVar, (byte) 1), 30L);
                } else if (!qia.T) {
                    if (jgbVar.u1 == null && jgbVar.w != null) {
                        ii9 ii9Var2 = new ii9(jgbVar.w.getContext(), jgbVar.s);
                        jgbVar.u1 = ii9Var2;
                        ii9Var2.setAlpha(0.0f);
                        jgbVar.w.addView(jgbVar.u1);
                    }
                    ii9 ii9Var3 = jgbVar.u1;
                    if (ii9Var3 != null) {
                        ii9Var3.setOnClickListener(new iwa(this, (byte) 14));
                        jgbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new cgb(this, (byte) 1)).start();
                    }
                    qia.F(true);
                }
                jgbVar.U();
                jgbVar.J0.e();
                return;
        }
    }
}
