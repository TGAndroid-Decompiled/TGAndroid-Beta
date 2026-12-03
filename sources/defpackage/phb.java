package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class phb extends AnimatorListenerAdapter {
    public final byte a;
    public final gib b;

    public phb(gib gibVar, byte b) {
        this.a = b;
        this.b = gibVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        nb8 x;
        p79 p79Var;
        byte b = this.a;
        gib gibVar = this.b;
        nb8 nb8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dib dibVar = gibVar.t0;
                vhb vhbVar = gibVar.w;
                if (vhbVar != null) {
                    vhbVar.a(true);
                }
                gibVar.l();
                gibVar.J0.e();
                bk9 bk9Var = gibVar.u1;
                if (bk9Var != null) {
                    bk9Var.b();
                    ol.C2(gibVar.u1);
                    gibVar.u1 = null;
                }
                ImageReceiver imageReceiver = dibVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    dibVar.b = null;
                }
                ImageReceiver imageReceiver2 = dibVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    dibVar.c.v0(true, true);
                }
                if (dibVar.d != null && (x = gibVar.x()) != null && (p79Var = x.i1.d) != null) {
                    p79 p79Var2 = dibVar.d;
                    p79Var2.getClass();
                    p79Var2.c = p79Var.c;
                    p79Var2.f = p79Var.f;
                    p79Var2.b = p79Var.b;
                    p79Var2.a = System.currentTimeMillis();
                    p79Var2.c();
                }
                z30 z30Var = gibVar.G0;
                if (z30Var != null) {
                    z30Var.m();
                }
                SurfaceView surfaceView = gibVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                gibVar.M();
                try {
                    ol.d3(new ncb(this, (byte) 11));
                } catch (Exception unused) {
                }
                gibVar.n0 = false;
                gibVar.d = false;
                va8 va8Var = gibVar.o1;
                if (va8Var != null) {
                    va8Var.run();
                    gibVar.o1 = null;
                    return;
                }
                return;
            case 1:
                gibVar.I = null;
                gibVar.a0 = 0.0f;
                gibVar.e0 = 0.0f;
                whb whbVar = gibVar.o0;
                if (whbVar != null) {
                    nb8Var = whbVar.getCurrentPeerView();
                }
                if (nb8Var != null) {
                    nb8Var.invalidate();
                    return;
                }
                return;
            default:
                dib dibVar2 = gibVar.t0;
                gibVar.V = 1.0f;
                gibVar.l();
                gib.x1 = false;
                vhb vhbVar2 = gibVar.w;
                if (vhbVar2 != null) {
                    vhbVar2.a(true);
                }
                uhb uhbVar = gibVar.s;
                if (uhbVar != null) {
                    uhbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = dibVar2.b;
                if (imageReceiver3 != null && !gibVar.d) {
                    imageReceiver3.v0(true, true);
                    dibVar2.b = null;
                }
                ImageReceiver imageReceiver4 = dibVar2.c;
                if (imageReceiver4 != null && !gibVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    dibVar2.c.v0(true, true);
                    dibVar2.c = null;
                }
                nb8 x2 = gibVar.x();
                if (x2 != null) {
                    x2.e1(false);
                }
                wd6 wd6Var = gibVar.B0;
                if (wd6Var != null) {
                    wd6Var.F((1.0f - gibVar.W) * gibVar.V);
                }
                if (gibVar.w1) {
                    gibVar.w1 = false;
                    gibVar.m();
                    ol.e3(new va8(gibVar, (byte) 1), 30L);
                } else if (!lka.S) {
                    if (gibVar.u1 == null && gibVar.w != null) {
                        bk9 bk9Var2 = new bk9(gibVar.w.getContext(), gibVar.s);
                        gibVar.u1 = bk9Var2;
                        bk9Var2.setAlpha(0.0f);
                        gibVar.w.addView(gibVar.u1);
                    }
                    bk9 bk9Var3 = gibVar.u1;
                    if (bk9Var3 != null) {
                        bk9Var3.setOnClickListener(new fya(this, (byte) 14));
                        gibVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new zhb(this, (byte) 1)).start();
                    }
                    lka.F(true);
                }
                gibVar.U();
                gibVar.J0.e();
                return;
        }
    }
}
