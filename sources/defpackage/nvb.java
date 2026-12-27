package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class nvb extends AnimatorListenerAdapter {
    public final byte a;
    public final ewb b;

    public nvb(ewb ewbVar, byte b) {
        this.a = b;
        this.b = ewbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fn8 x;
        vj9 vj9Var;
        byte b = this.a;
        ewb ewbVar = this.b;
        fn8 fn8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bwb bwbVar = ewbVar.w0;
                tvb tvbVar = ewbVar.w;
                if (tvbVar != null) {
                    tvbVar.a(true);
                }
                ewbVar.l();
                ewbVar.M0.e();
                zv9 zv9Var = ewbVar.x1;
                if (zv9Var != null) {
                    zv9Var.b();
                    an.F2(ewbVar.x1);
                    ewbVar.x1 = null;
                }
                ImageReceiver imageReceiver = bwbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(true, true);
                    bwbVar.b = null;
                }
                ImageReceiver imageReceiver2 = bwbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    bwbVar.c.u0(true, true);
                }
                if (bwbVar.d != null && (x = ewbVar.x()) != null && (vj9Var = x.S0.d) != null) {
                    vj9 vj9Var2 = bwbVar.d;
                    vj9Var2.getClass();
                    vj9Var2.c = vj9Var.c;
                    vj9Var2.f = vj9Var.f;
                    vj9Var2.b = vj9Var.b;
                    vj9Var2.a = System.currentTimeMillis();
                    vj9Var2.c();
                }
                s50 s50Var = ewbVar.J0;
                if (s50Var != null) {
                    s50Var.m();
                }
                SurfaceView surfaceView = ewbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                ewbVar.M();
                try {
                    an.h3(new oub(this, (byte) 3));
                } catch (Exception unused) {
                }
                ewbVar.q0 = false;
                ewbVar.d = false;
                pm8 pm8Var = ewbVar.r1;
                if (pm8Var != null) {
                    pm8Var.run();
                    ewbVar.r1 = null;
                    return;
                }
                return;
            case 1:
                ewbVar.L = null;
                ewbVar.d0 = 0.0f;
                ewbVar.h0 = 0.0f;
                uvb uvbVar = ewbVar.r0;
                if (uvbVar != null) {
                    fn8Var = uvbVar.getCurrentPeerView();
                }
                if (fn8Var != null) {
                    fn8Var.invalidate();
                    return;
                }
                return;
            default:
                bwb bwbVar2 = ewbVar.w0;
                ewbVar.Y = 1.0f;
                ewbVar.l();
                ewb.A1 = false;
                tvb tvbVar2 = ewbVar.w;
                if (tvbVar2 != null) {
                    tvbVar2.a(true);
                }
                svb svbVar = ewbVar.s;
                if (svbVar != null) {
                    svbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = bwbVar2.b;
                if (imageReceiver3 != null && !ewbVar.d) {
                    imageReceiver3.u0(true, true);
                    bwbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = bwbVar2.c;
                if (imageReceiver4 != null && !ewbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    bwbVar2.c.u0(true, true);
                    bwbVar2.c = null;
                }
                fn8 x2 = ewbVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                ym6 ym6Var = ewbVar.E0;
                if (ym6Var != null) {
                    ym6Var.F((1.0f - ewbVar.Z) * ewbVar.Y);
                }
                if (ewbVar.z1) {
                    ewbVar.z1 = false;
                    ewbVar.n();
                    an.i3(new pm8(ewbVar, (byte) 1), 30L);
                } else if (!pxa.S) {
                    if (ewbVar.x1 == null && ewbVar.w != null) {
                        zv9 zv9Var2 = new zv9(ewbVar.w.getContext(), ewbVar.s);
                        ewbVar.x1 = zv9Var2;
                        zv9Var2.setAlpha(0.0f);
                        ewbVar.w.addView(ewbVar.x1);
                    }
                    zv9 zv9Var3 = ewbVar.x1;
                    if (zv9Var3 != null) {
                        zv9Var3.setOnClickListener(new nta(this, (byte) 23));
                        ewbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new xvb(this, (byte) 1)).start();
                    }
                    pxa.H(true);
                }
                ewbVar.U();
                ewbVar.M0.e();
                return;
        }
    }
}
