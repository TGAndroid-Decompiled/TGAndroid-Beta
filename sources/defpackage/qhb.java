package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class qhb extends AnimatorListenerAdapter {
    public final byte a;
    public final hib b;

    public qhb(hib hibVar, byte b) {
        this.a = b;
        this.b = hibVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ob8 x;
        q79 q79Var;
        byte b = this.a;
        hib hibVar = this.b;
        ob8 ob8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                eib eibVar = hibVar.t0;
                whb whbVar = hibVar.w;
                if (whbVar != null) {
                    whbVar.a(true);
                }
                hibVar.l();
                hibVar.J0.e();
                ck9 ck9Var = hibVar.u1;
                if (ck9Var != null) {
                    ck9Var.b();
                    pl.D2(hibVar.u1);
                    hibVar.u1 = null;
                }
                ImageReceiver imageReceiver = eibVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    eibVar.b = null;
                }
                ImageReceiver imageReceiver2 = eibVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    eibVar.c.v0(true, true);
                }
                if (eibVar.d != null && (x = hibVar.x()) != null && (q79Var = x.i1.d) != null) {
                    q79 q79Var2 = eibVar.d;
                    q79Var2.getClass();
                    q79Var2.c = q79Var.c;
                    q79Var2.f = q79Var.f;
                    q79Var2.b = q79Var.b;
                    q79Var2.a = System.currentTimeMillis();
                    q79Var2.c();
                }
                a40 a40Var = hibVar.G0;
                if (a40Var != null) {
                    a40Var.m();
                }
                SurfaceView surfaceView = hibVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                hibVar.M();
                try {
                    pl.e3(new jcb(this, (byte) 12));
                } catch (Exception unused) {
                }
                hibVar.n0 = false;
                hibVar.d = false;
                wa8 wa8Var = hibVar.o1;
                if (wa8Var != null) {
                    wa8Var.run();
                    hibVar.o1 = null;
                    return;
                }
                return;
            case 1:
                hibVar.I = null;
                hibVar.a0 = 0.0f;
                hibVar.e0 = 0.0f;
                xhb xhbVar = hibVar.o0;
                if (xhbVar != null) {
                    ob8Var = xhbVar.getCurrentPeerView();
                }
                if (ob8Var != null) {
                    ob8Var.invalidate();
                    return;
                }
                return;
            default:
                eib eibVar2 = hibVar.t0;
                hibVar.V = 1.0f;
                hibVar.l();
                hib.x1 = false;
                whb whbVar2 = hibVar.w;
                if (whbVar2 != null) {
                    whbVar2.a(true);
                }
                vhb vhbVar = hibVar.s;
                if (vhbVar != null) {
                    vhbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = eibVar2.b;
                if (imageReceiver3 != null && !hibVar.d) {
                    imageReceiver3.v0(true, true);
                    eibVar2.b = null;
                }
                ImageReceiver imageReceiver4 = eibVar2.c;
                if (imageReceiver4 != null && !hibVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    eibVar2.c.v0(true, true);
                    eibVar2.c = null;
                }
                ob8 x2 = hibVar.x();
                if (x2 != null) {
                    x2.e1(false);
                }
                yd6 yd6Var = hibVar.B0;
                if (yd6Var != null) {
                    yd6Var.F((1.0f - hibVar.W) * hibVar.V);
                }
                if (hibVar.w1) {
                    hibVar.w1 = false;
                    hibVar.m();
                    pl.f3(new wa8(hibVar, (byte) 1), 30L);
                } else if (!mka.S) {
                    if (hibVar.u1 == null && hibVar.w != null) {
                        ck9 ck9Var2 = new ck9(hibVar.w.getContext(), hibVar.s);
                        hibVar.u1 = ck9Var2;
                        ck9Var2.setAlpha(0.0f);
                        hibVar.w.addView(hibVar.u1);
                    }
                    ck9 ck9Var3 = hibVar.u1;
                    if (ck9Var3 != null) {
                        ck9Var3.setOnClickListener(new gya(this, (byte) 14));
                        hibVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new aib(this, (byte) 1)).start();
                    }
                    mka.F(true);
                }
                hibVar.U();
                hibVar.J0.e();
                return;
        }
    }
}
