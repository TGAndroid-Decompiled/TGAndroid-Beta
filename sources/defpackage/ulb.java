package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class ulb extends AnimatorListenerAdapter {
    public final byte a;
    public final lmb b;

    public ulb(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        tg8 x;
        nc9 nc9Var;
        byte b = this.a;
        lmb lmbVar = this.b;
        tg8 tg8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                imb imbVar = lmbVar.w0;
                amb ambVar = lmbVar.w;
                if (ambVar != null) {
                    ambVar.a(true);
                }
                lmbVar.l();
                lmbVar.M0.e();
                mo9 mo9Var = lmbVar.x1;
                if (mo9Var != null) {
                    mo9Var.b();
                    nm.F2(lmbVar.x1);
                    lmbVar.x1 = null;
                }
                ImageReceiver imageReceiver = imbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(true, true);
                    imbVar.b = null;
                }
                ImageReceiver imageReceiver2 = imbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    imbVar.c.t0(true, true);
                }
                if (imbVar.d != null && (x = lmbVar.x()) != null && (nc9Var = x.S0.d) != null) {
                    nc9 nc9Var2 = imbVar.d;
                    nc9Var2.getClass();
                    nc9Var2.c = nc9Var.c;
                    nc9Var2.f = nc9Var.f;
                    nc9Var2.b = nc9Var.b;
                    nc9Var2.a = System.currentTimeMillis();
                    nc9Var2.c();
                }
                d50 d50Var = lmbVar.J0;
                if (d50Var != null) {
                    d50Var.m();
                }
                SurfaceView surfaceView = lmbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                lmbVar.M();
                try {
                    nm.h3(new vib(this, (byte) 8));
                } catch (Exception unused) {
                }
                lmbVar.q0 = false;
                lmbVar.d = false;
                dg8 dg8Var = lmbVar.r1;
                if (dg8Var != null) {
                    dg8Var.run();
                    lmbVar.r1 = null;
                    return;
                }
                return;
            case 1:
                lmbVar.L = null;
                lmbVar.d0 = 0.0f;
                lmbVar.h0 = 0.0f;
                bmb bmbVar = lmbVar.r0;
                if (bmbVar != null) {
                    tg8Var = bmbVar.getCurrentPeerView();
                }
                if (tg8Var != null) {
                    tg8Var.invalidate();
                    return;
                }
                return;
            default:
                imb imbVar2 = lmbVar.w0;
                lmbVar.Y = 1.0f;
                lmbVar.l();
                lmb.A1 = false;
                amb ambVar2 = lmbVar.w;
                if (ambVar2 != null) {
                    ambVar2.a(true);
                }
                zlb zlbVar = lmbVar.s;
                if (zlbVar != null) {
                    zlbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = imbVar2.b;
                if (imageReceiver3 != null && !lmbVar.d) {
                    imageReceiver3.t0(true, true);
                    imbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = imbVar2.c;
                if (imageReceiver4 != null && !lmbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    imbVar2.c.t0(true, true);
                    imbVar2.c = null;
                }
                tg8 x2 = lmbVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                wg6 wg6Var = lmbVar.E0;
                if (wg6Var != null) {
                    wg6Var.F((1.0f - lmbVar.Z) * lmbVar.Y);
                }
                if (lmbVar.z1) {
                    lmbVar.z1 = false;
                    lmbVar.n();
                    nm.i3(new dg8(lmbVar, (byte) 1), 30L);
                } else if (!apa.S) {
                    if (lmbVar.x1 == null && lmbVar.w != null) {
                        mo9 mo9Var2 = new mo9(lmbVar.w.getContext(), lmbVar.s);
                        lmbVar.x1 = mo9Var2;
                        mo9Var2.setAlpha(0.0f);
                        lmbVar.w.addView(lmbVar.x1);
                    }
                    mo9 mo9Var3 = lmbVar.x1;
                    if (mo9Var3 != null) {
                        mo9Var3.setOnClickListener(new yka(this, (byte) 23));
                        lmbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new emb(this, (byte) 1)).start();
                    }
                    apa.H(true);
                }
                lmbVar.U();
                lmbVar.M0.e();
                return;
        }
    }
}
