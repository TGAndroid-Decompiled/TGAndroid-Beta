package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class leb extends AnimatorListenerAdapter {
    public final byte a;
    public final cfb b;

    public leb(cfb cfbVar, byte b) {
        this.a = b;
        this.b = cfbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m88 w;
        o49 o49Var;
        byte b = this.a;
        cfb cfbVar = this.b;
        m88 m88Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zeb zebVar = cfbVar.t0;
                reb rebVar = cfbVar.w;
                if (rebVar != null) {
                    rebVar.a(true);
                }
                cfbVar.l();
                cfbVar.J0.e();
                bh9 bh9Var = cfbVar.u1;
                if (bh9Var != null) {
                    bh9Var.b();
                    gl.C2(cfbVar.u1);
                    cfbVar.u1 = null;
                }
                ImageReceiver imageReceiver = zebVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    zebVar.b = null;
                }
                ImageReceiver imageReceiver2 = zebVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    zebVar.c.v0(true, true);
                }
                if (zebVar.d != null && (w = cfbVar.w()) != null && (o49Var = w.Y0.d) != null) {
                    o49 o49Var2 = zebVar.d;
                    o49Var2.getClass();
                    o49Var2.c = o49Var.c;
                    o49Var2.f = o49Var.f;
                    o49Var2.b = o49Var.b;
                    o49Var2.a = System.currentTimeMillis();
                    o49Var2.c();
                }
                c30 c30Var = cfbVar.G0;
                if (c30Var != null) {
                    c30Var.m();
                }
                SurfaceView surfaceView = cfbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                cfbVar.M();
                try {
                    gl.d3(new ibb(this, (byte) 8));
                } catch (Exception unused) {
                }
                cfbVar.n0 = false;
                cfbVar.d = false;
                v78 v78Var = cfbVar.o1;
                if (v78Var != null) {
                    v78Var.run();
                    cfbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                cfbVar.I = null;
                cfbVar.a0 = 0.0f;
                cfbVar.e0 = 0.0f;
                seb sebVar = cfbVar.o0;
                if (sebVar != null) {
                    m88Var = sebVar.getCurrentPeerView();
                }
                if (m88Var != null) {
                    m88Var.invalidate();
                    return;
                }
                return;
            default:
                zeb zebVar2 = cfbVar.t0;
                cfbVar.V = 1.0f;
                cfbVar.l();
                cfb.x1 = false;
                reb rebVar2 = cfbVar.w;
                if (rebVar2 != null) {
                    rebVar2.a(true);
                }
                qeb qebVar = cfbVar.s;
                if (qebVar != null) {
                    qebVar.invalidate();
                }
                ImageReceiver imageReceiver3 = zebVar2.b;
                if (imageReceiver3 != null && !cfbVar.d) {
                    imageReceiver3.v0(true, true);
                    zebVar2.b = null;
                }
                ImageReceiver imageReceiver4 = zebVar2.c;
                if (imageReceiver4 != null && !cfbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    zebVar2.c.v0(true, true);
                    zebVar2.c = null;
                }
                m88 w2 = cfbVar.w();
                if (w2 != null) {
                    w2.c1(false);
                }
                ab6 ab6Var = cfbVar.B0;
                if (ab6Var != null) {
                    ab6Var.F((1.0f - cfbVar.W) * cfbVar.V);
                }
                if (cfbVar.w1) {
                    cfbVar.w1 = false;
                    cfbVar.m();
                    gl.e3(new v78(cfbVar, (byte) 1), 30L);
                } else if (!kha.T) {
                    if (cfbVar.u1 == null && cfbVar.w != null) {
                        bh9 bh9Var2 = new bh9(cfbVar.w.getContext(), cfbVar.s);
                        cfbVar.u1 = bh9Var2;
                        bh9Var2.setAlpha(0.0f);
                        cfbVar.w.addView(cfbVar.u1);
                    }
                    bh9 bh9Var3 = cfbVar.u1;
                    if (bh9Var3 != null) {
                        bh9Var3.setOnClickListener(new ava(this, (byte) 14));
                        cfbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new veb(this, (byte) 1)).start();
                    }
                    kha.F(true);
                }
                cfbVar.U();
                cfbVar.J0.e();
                return;
        }
    }
}
