package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class peb extends AnimatorListenerAdapter {
    public final byte a;
    public final efb b;

    public peb(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xb8 x;
        f79 f79Var;
        byte b = this.a;
        efb efbVar = this.b;
        xb8 xb8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bfb bfbVar = efbVar.w0;
                ueb uebVar = efbVar.w;
                if (uebVar != null) {
                    uebVar.a(true);
                }
                efbVar.l();
                efbVar.M0.e();
                zi9 zi9Var = efbVar.x1;
                if (zi9Var != null) {
                    zi9Var.b();
                    pm.F2(efbVar.x1);
                    efbVar.x1 = null;
                }
                ImageReceiver imageReceiver = bfbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(true, true);
                    bfbVar.b = null;
                }
                ImageReceiver imageReceiver2 = bfbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    bfbVar.c.t0(true, true);
                }
                if (bfbVar.d != null && (x = efbVar.x()) != null && (f79Var = x.S0.d) != null) {
                    f79 f79Var2 = bfbVar.d;
                    f79Var2.getClass();
                    f79Var2.c = f79Var.c;
                    f79Var2.f = f79Var.f;
                    f79Var2.b = f79Var.b;
                    f79Var2.a = System.currentTimeMillis();
                    f79Var2.c();
                }
                y40 y40Var = efbVar.J0;
                if (y40Var != null) {
                    y40Var.m();
                }
                SurfaceView surfaceView = efbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                efbVar.M();
                try {
                    pm.h3(new ocb(this, (byte) 5));
                } catch (Exception unused) {
                }
                efbVar.q0 = false;
                efbVar.d = false;
                hb8 hb8Var = efbVar.r1;
                if (hb8Var != null) {
                    hb8Var.run();
                    efbVar.r1 = null;
                    return;
                }
                return;
            case 1:
                efbVar.L = null;
                efbVar.d0 = 0.0f;
                efbVar.h0 = 0.0f;
                veb vebVar = efbVar.r0;
                if (vebVar != null) {
                    xb8Var = vebVar.getCurrentPeerView();
                }
                if (xb8Var != null) {
                    xb8Var.invalidate();
                    return;
                }
                return;
            default:
                bfb bfbVar2 = efbVar.w0;
                efbVar.Y = 1.0f;
                efbVar.l();
                efb.A1 = false;
                ueb uebVar2 = efbVar.w;
                if (uebVar2 != null) {
                    uebVar2.a(true);
                }
                teb tebVar = efbVar.s;
                if (tebVar != null) {
                    tebVar.invalidate();
                }
                ImageReceiver imageReceiver3 = bfbVar2.b;
                if (imageReceiver3 != null && !efbVar.d) {
                    imageReceiver3.t0(true, true);
                    bfbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = bfbVar2.c;
                if (imageReceiver4 != null && !efbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    bfbVar2.c.t0(true, true);
                    bfbVar2.c = null;
                }
                xb8 x2 = efbVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                id6 id6Var = efbVar.E0;
                if (id6Var != null) {
                    id6Var.F((1.0f - efbVar.Z) * efbVar.Y);
                }
                if (efbVar.z1) {
                    efbVar.z1 = false;
                    efbVar.m();
                    pm.i3(new hb8(efbVar, (byte) 1), 30L);
                } else if (!oia.S) {
                    if (efbVar.x1 == null && efbVar.w != null) {
                        zi9 zi9Var2 = new zi9(efbVar.w.getContext(), efbVar.s);
                        efbVar.x1 = zi9Var2;
                        zi9Var2.setAlpha(0.0f);
                        efbVar.w.addView(efbVar.x1);
                    }
                    zi9 zi9Var3 = efbVar.x1;
                    if (zi9Var3 != null) {
                        zi9Var3.setOnClickListener(new nea(this, (byte) 23));
                        efbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new xeb(this, (byte) 1)).start();
                    }
                    oia.H(true);
                }
                efbVar.U();
                efbVar.M0.e();
                return;
        }
    }
}
