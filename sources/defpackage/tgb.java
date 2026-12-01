package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class tgb extends AnimatorListenerAdapter {
    public final byte a;
    public final khb b;

    public tgb(khb khbVar, byte b) {
        this.a = b;
        this.b = khbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ua8 w;
        t69 t69Var;
        byte b = this.a;
        khb khbVar = this.b;
        ua8 ua8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hhb hhbVar = khbVar.t0;
                zgb zgbVar = khbVar.w;
                if (zgbVar != null) {
                    zgbVar.a(true);
                }
                khbVar.l();
                khbVar.J0.e();
                jj9 jj9Var = khbVar.u1;
                if (jj9Var != null) {
                    jj9Var.b();
                    gl.C2(khbVar.u1);
                    khbVar.u1 = null;
                }
                ImageReceiver imageReceiver = hhbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    hhbVar.b = null;
                }
                ImageReceiver imageReceiver2 = hhbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    hhbVar.c.v0(true, true);
                }
                if (hhbVar.d != null && (w = khbVar.w()) != null && (t69Var = w.e1.d) != null) {
                    t69 t69Var2 = hhbVar.d;
                    t69Var2.getClass();
                    t69Var2.c = t69Var.c;
                    t69Var2.f = t69Var.f;
                    t69Var2.b = t69Var.b;
                    t69Var2.a = System.currentTimeMillis();
                    t69Var2.c();
                }
                m30 m30Var = khbVar.G0;
                if (m30Var != null) {
                    m30Var.m();
                }
                SurfaceView surfaceView = khbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                khbVar.M();
                try {
                    gl.d3(new lbb(this, (byte) 13));
                } catch (Exception unused) {
                }
                khbVar.n0 = false;
                khbVar.d = false;
                ca8 ca8Var = khbVar.o1;
                if (ca8Var != null) {
                    ca8Var.run();
                    khbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                khbVar.I = null;
                khbVar.a0 = 0.0f;
                khbVar.e0 = 0.0f;
                ahb ahbVar = khbVar.o0;
                if (ahbVar != null) {
                    ua8Var = ahbVar.getCurrentPeerView();
                }
                if (ua8Var != null) {
                    ua8Var.invalidate();
                    return;
                }
                return;
            default:
                hhb hhbVar2 = khbVar.t0;
                khbVar.V = 1.0f;
                khbVar.l();
                khb.x1 = false;
                zgb zgbVar2 = khbVar.w;
                if (zgbVar2 != null) {
                    zgbVar2.a(true);
                }
                ygb ygbVar = khbVar.s;
                if (ygbVar != null) {
                    ygbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = hhbVar2.b;
                if (imageReceiver3 != null && !khbVar.d) {
                    imageReceiver3.v0(true, true);
                    hhbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = hhbVar2.c;
                if (imageReceiver4 != null && !khbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    hhbVar2.c.v0(true, true);
                    hhbVar2.c = null;
                }
                ua8 w2 = khbVar.w();
                if (w2 != null) {
                    w2.c1(false);
                }
                cd6 cd6Var = khbVar.B0;
                if (cd6Var != null) {
                    cd6Var.F((1.0f - khbVar.W) * khbVar.V);
                }
                if (khbVar.w1) {
                    khbVar.w1 = false;
                    khbVar.m();
                    gl.e3(new ca8(khbVar, (byte) 1), 30L);
                } else if (!sja.T) {
                    if (khbVar.u1 == null && khbVar.w != null) {
                        jj9 jj9Var2 = new jj9(khbVar.w.getContext(), khbVar.s);
                        khbVar.u1 = jj9Var2;
                        jj9Var2.setAlpha(0.0f);
                        khbVar.w.addView(khbVar.u1);
                    }
                    jj9 jj9Var3 = khbVar.u1;
                    if (jj9Var3 != null) {
                        jj9Var3.setOnClickListener(new jxa(this, (byte) 14));
                        khbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new dhb(this, (byte) 1)).start();
                    }
                    sja.F(true);
                }
                khbVar.U();
                khbVar.J0.e();
                return;
        }
    }
}
