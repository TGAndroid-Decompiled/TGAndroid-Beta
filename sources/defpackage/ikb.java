package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class ikb extends AnimatorListenerAdapter {
    public final byte a;
    public final zkb b;

    public ikb(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ie8 w;
        na9 na9Var;
        byte b = this.a;
        zkb zkbVar = this.b;
        ie8 ie8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                wkb wkbVar = zkbVar.t0;
                okb okbVar = zkbVar.w;
                if (okbVar != null) {
                    okbVar.a(true);
                }
                zkbVar.l();
                zkbVar.J0.e();
                nm9 nm9Var = zkbVar.u1;
                if (nm9Var != null) {
                    nm9Var.b();
                    bm.E2(zkbVar.u1);
                    zkbVar.u1 = null;
                }
                ImageReceiver imageReceiver = wkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    wkbVar.b = null;
                }
                ImageReceiver imageReceiver2 = wkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    wkbVar.c.v0(true, true);
                }
                if (wkbVar.d != null && (w = zkbVar.w()) != null && (na9Var = w.O0.d) != null) {
                    na9 na9Var2 = wkbVar.d;
                    na9Var2.getClass();
                    na9Var2.c = na9Var.c;
                    na9Var2.f = na9Var.f;
                    na9Var2.b = na9Var.b;
                    na9Var2.a = System.currentTimeMillis();
                    na9Var2.c();
                }
                k40 k40Var = zkbVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = zkbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                zkbVar.M();
                try {
                    bm.f3(new n7b(this, (byte) 23));
                } catch (Exception unused) {
                }
                zkbVar.n0 = false;
                zkbVar.d = false;
                rd8 rd8Var = zkbVar.o1;
                if (rd8Var != null) {
                    rd8Var.run();
                    zkbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                zkbVar.I = null;
                zkbVar.a0 = 0.0f;
                zkbVar.e0 = 0.0f;
                pkb pkbVar = zkbVar.o0;
                if (pkbVar != null) {
                    ie8Var = pkbVar.getCurrentPeerView();
                }
                if (ie8Var != null) {
                    ie8Var.invalidate();
                    return;
                }
                return;
            default:
                wkb wkbVar2 = zkbVar.t0;
                zkbVar.V = 1.0f;
                zkbVar.l();
                zkb.x1 = false;
                okb okbVar2 = zkbVar.w;
                if (okbVar2 != null) {
                    okbVar2.a(true);
                }
                nkb nkbVar = zkbVar.s;
                if (nkbVar != null) {
                    nkbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = wkbVar2.b;
                if (imageReceiver3 != null && !zkbVar.d) {
                    imageReceiver3.v0(true, true);
                    wkbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = wkbVar2.c;
                if (imageReceiver4 != null && !zkbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    wkbVar2.c.v0(true, true);
                    wkbVar2.c = null;
                }
                ie8 w2 = zkbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                sf6 sf6Var = zkbVar.B0;
                if (sf6Var != null) {
                    sf6Var.F((1.0f - zkbVar.W) * zkbVar.V);
                }
                if (zkbVar.w1) {
                    zkbVar.w1 = false;
                    zkbVar.m();
                    bm.g3(new rd8(zkbVar, (byte) 1), 30L);
                } else if (!bna.T) {
                    if (zkbVar.u1 == null && zkbVar.w != null) {
                        nm9 nm9Var2 = new nm9(zkbVar.w.getContext(), zkbVar.s);
                        zkbVar.u1 = nm9Var2;
                        nm9Var2.setAlpha(0.0f);
                        zkbVar.w.addView(zkbVar.u1);
                    }
                    nm9 nm9Var3 = zkbVar.u1;
                    if (nm9Var3 != null) {
                        nm9Var3.setOnClickListener(new lra(this, (byte) 18));
                        zkbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new skb(this, (byte) 1)).start();
                    }
                    bna.F(true);
                }
                zkbVar.U();
                zkbVar.J0.e();
                return;
        }
    }
}
