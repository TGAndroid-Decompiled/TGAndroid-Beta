package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class ueb extends AnimatorListenerAdapter {
    public final byte a;
    public final lfb b;

    public ueb(lfb lfbVar, byte b) {
        this.a = b;
        this.b = lfbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        x88 w;
        v49 v49Var;
        byte b = this.a;
        lfb lfbVar = this.b;
        x88 x88Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ifb ifbVar = lfbVar.t0;
                afb afbVar = lfbVar.w;
                if (afbVar != null) {
                    afbVar.a(true);
                }
                lfbVar.l();
                lfbVar.J0.e();
                d9b d9bVar = lfbVar.u1;
                if (d9bVar != null) {
                    d9bVar.b();
                    hm.B2(lfbVar.u1);
                    lfbVar.u1 = null;
                }
                ImageReceiver imageReceiver = ifbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    ifbVar.b = null;
                }
                ImageReceiver imageReceiver2 = ifbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    ifbVar.c.v0(true, true);
                }
                if (ifbVar.d != null && (w = lfbVar.w()) != null && (v49Var = w.e1.d) != null) {
                    v49 v49Var2 = ifbVar.d;
                    v49Var2.getClass();
                    v49Var2.c = v49Var.c;
                    v49Var2.f = v49Var.f;
                    v49Var2.b = v49Var.b;
                    v49Var2.a = System.currentTimeMillis();
                    v49Var2.c();
                }
                c40 c40Var = lfbVar.G0;
                if (c40Var != null) {
                    c40Var.m();
                }
                SurfaceView surfaceView = lfbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                lfbVar.M();
                try {
                    hm.c3(new bab(this, (byte) 10));
                } catch (Exception unused) {
                }
                lfbVar.n0 = false;
                lfbVar.d = false;
                g88 g88Var = lfbVar.o1;
                if (g88Var != null) {
                    g88Var.run();
                    lfbVar.o1 = null;
                    return;
                }
                return;
            case 1:
                lfbVar.I = null;
                lfbVar.a0 = 0.0f;
                lfbVar.e0 = 0.0f;
                bfb bfbVar = lfbVar.o0;
                if (bfbVar != null) {
                    x88Var = bfbVar.getCurrentPeerView();
                }
                if (x88Var != null) {
                    x88Var.invalidate();
                    return;
                }
                return;
            default:
                ifb ifbVar2 = lfbVar.t0;
                lfbVar.V = 1.0f;
                lfbVar.l();
                lfb.x1 = false;
                afb afbVar2 = lfbVar.w;
                if (afbVar2 != null) {
                    afbVar2.a(true);
                }
                zeb zebVar = lfbVar.s;
                if (zebVar != null) {
                    zebVar.invalidate();
                }
                ImageReceiver imageReceiver3 = ifbVar2.b;
                if (imageReceiver3 != null && !lfbVar.d) {
                    imageReceiver3.v0(true, true);
                    ifbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = ifbVar2.c;
                if (imageReceiver4 != null && !lfbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    ifbVar2.c.v0(true, true);
                    ifbVar2.c = null;
                }
                x88 w2 = lfbVar.w();
                if (w2 != null) {
                    w2.c1(false);
                }
                wb6 wb6Var = lfbVar.B0;
                if (wb6Var != null) {
                    wb6Var.F((1.0f - lfbVar.W) * lfbVar.V);
                }
                if (lfbVar.w1) {
                    lfbVar.w1 = false;
                    lfbVar.m();
                    hm.d3(new g88(lfbVar, (byte) 1), 30L);
                } else if (!rha.T) {
                    if (lfbVar.u1 == null && lfbVar.w != null) {
                        d9b d9bVar2 = new d9b(lfbVar.w.getContext(), lfbVar.s);
                        lfbVar.u1 = d9bVar2;
                        d9bVar2.setAlpha(0.0f);
                        lfbVar.w.addView(lfbVar.u1);
                    }
                    d9b d9bVar3 = lfbVar.u1;
                    if (d9bVar3 != null) {
                        d9bVar3.setOnClickListener(new ama(this, (byte) 17));
                        lfbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new efb(this, (byte) 1)).start();
                    }
                    rha.F(true);
                }
                lfbVar.U();
                lfbVar.J0.e();
                return;
        }
    }
}
