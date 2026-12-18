package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class ttb extends AnimatorListenerAdapter {
    public final byte a;
    public final kub b;

    public ttb(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xl8 x;
        gi9 gi9Var;
        byte b = this.a;
        kub kubVar = this.b;
        xl8 xl8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hub hubVar = kubVar.w0;
                ztb ztbVar = kubVar.w;
                if (ztbVar != null) {
                    ztbVar.a(true);
                }
                kubVar.l();
                kubVar.M0.e();
                nu9 nu9Var = kubVar.x1;
                if (nu9Var != null) {
                    nu9Var.b();
                    cm.E2(kubVar.x1);
                    kubVar.x1 = null;
                }
                ImageReceiver imageReceiver = hubVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(true, true);
                    hubVar.b = null;
                }
                ImageReceiver imageReceiver2 = hubVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    hubVar.c.u0(true, true);
                }
                if (hubVar.d != null && (x = kubVar.x()) != null && (gi9Var = x.S0.d) != null) {
                    gi9 gi9Var2 = hubVar.d;
                    gi9Var2.getClass();
                    gi9Var2.c = gi9Var.c;
                    gi9Var2.f = gi9Var.f;
                    gi9Var2.b = gi9Var.b;
                    gi9Var2.a = System.currentTimeMillis();
                    gi9Var2.c();
                }
                u40 u40Var = kubVar.J0;
                if (u40Var != null) {
                    u40Var.m();
                }
                SurfaceView surfaceView = kubVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                kubVar.M();
                try {
                    cm.f3(new stb(this, (byte) 0));
                } catch (Exception unused) {
                }
                kubVar.q0 = false;
                kubVar.d = false;
                hl8 hl8Var = kubVar.r1;
                if (hl8Var != null) {
                    hl8Var.run();
                    kubVar.r1 = null;
                    return;
                }
                return;
            case 1:
                kubVar.L = null;
                kubVar.d0 = 0.0f;
                kubVar.h0 = 0.0f;
                aub aubVar = kubVar.r0;
                if (aubVar != null) {
                    xl8Var = aubVar.getCurrentPeerView();
                }
                if (xl8Var != null) {
                    xl8Var.invalidate();
                    return;
                }
                return;
            default:
                hub hubVar2 = kubVar.w0;
                kubVar.Y = 1.0f;
                kubVar.l();
                kub.A1 = false;
                ztb ztbVar2 = kubVar.w;
                if (ztbVar2 != null) {
                    ztbVar2.a(true);
                }
                ytb ytbVar = kubVar.s;
                if (ytbVar != null) {
                    ytbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = hubVar2.b;
                if (imageReceiver3 != null && !kubVar.d) {
                    imageReceiver3.u0(true, true);
                    hubVar2.b = null;
                }
                ImageReceiver imageReceiver4 = hubVar2.c;
                if (imageReceiver4 != null && !kubVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    hubVar2.c.u0(true, true);
                    hubVar2.c = null;
                }
                xl8 x2 = kubVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                wl6 wl6Var = kubVar.E0;
                if (wl6Var != null) {
                    wl6Var.F((1.0f - kubVar.Z) * kubVar.Y);
                }
                if (kubVar.z1) {
                    kubVar.z1 = false;
                    kubVar.n();
                    cm.g3(new hl8(kubVar, (byte) 1), 30L);
                } else if (!hwa.T) {
                    if (kubVar.x1 == null && kubVar.w != null) {
                        nu9 nu9Var2 = new nu9(kubVar.w.getContext(), kubVar.s);
                        kubVar.x1 = nu9Var2;
                        nu9Var2.setAlpha(0.0f);
                        kubVar.w.addView(kubVar.x1);
                    }
                    nu9 nu9Var3 = kubVar.x1;
                    if (nu9Var3 != null) {
                        nu9Var3.setOnClickListener(new wya(this, (byte) 20));
                        kubVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new dub(this, (byte) 1)).start();
                    }
                    hwa.F(true);
                }
                kubVar.U();
                kubVar.M0.e();
                return;
        }
    }
}
