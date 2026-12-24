package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;
public final class uvb extends AnimatorListenerAdapter {
    public final byte a;
    public final lwb b;

    public uvb(lwb lwbVar, byte b) {
        this.a = b;
        this.b = lwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jn8 w;
        ak9 ak9Var;
        byte b = this.a;
        lwb lwbVar = this.b;
        jn8 jn8Var = null;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                iwb iwbVar = lwbVar.w0;
                awb awbVar = lwbVar.w;
                if (awbVar != null) {
                    awbVar.a(true);
                }
                lwbVar.l();
                lwbVar.M0.e();
                ew9 ew9Var = lwbVar.x1;
                if (ew9Var != null) {
                    ew9Var.b();
                    cn.F2(lwbVar.x1);
                    lwbVar.x1 = null;
                }
                ImageReceiver imageReceiver = iwbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(true, true);
                    iwbVar.b = null;
                }
                ImageReceiver imageReceiver2 = iwbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    iwbVar.c.u0(true, true);
                }
                if (iwbVar.d != null && (w = lwbVar.w()) != null && (ak9Var = w.S0.d) != null) {
                    ak9 ak9Var2 = iwbVar.d;
                    ak9Var2.getClass();
                    ak9Var2.c = ak9Var.c;
                    ak9Var2.f = ak9Var.f;
                    ak9Var2.b = ak9Var.b;
                    ak9Var2.a = System.currentTimeMillis();
                    ak9Var2.c();
                }
                u50 u50Var = lwbVar.J0;
                if (u50Var != null) {
                    u50Var.m();
                }
                SurfaceView surfaceView = lwbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                lwbVar.M();
                try {
                    cn.g3(new vub(this, (byte) 3));
                } catch (Exception unused) {
                }
                lwbVar.q0 = false;
                lwbVar.d = false;
                tm8 tm8Var = lwbVar.r1;
                if (tm8Var != null) {
                    tm8Var.run();
                    lwbVar.r1 = null;
                    return;
                }
                return;
            case 1:
                lwbVar.L = null;
                lwbVar.d0 = 0.0f;
                lwbVar.h0 = 0.0f;
                bwb bwbVar = lwbVar.r0;
                if (bwbVar != null) {
                    jn8Var = bwbVar.getCurrentPeerView();
                }
                if (jn8Var != null) {
                    jn8Var.invalidate();
                    return;
                }
                return;
            default:
                iwb iwbVar2 = lwbVar.w0;
                lwbVar.Y = 1.0f;
                lwbVar.l();
                lwb.A1 = false;
                awb awbVar2 = lwbVar.w;
                if (awbVar2 != null) {
                    awbVar2.a(true);
                }
                zvb zvbVar = lwbVar.s;
                if (zvbVar != null) {
                    zvbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = iwbVar2.b;
                if (imageReceiver3 != null && !lwbVar.d) {
                    imageReceiver3.u0(true, true);
                    iwbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = iwbVar2.c;
                if (imageReceiver4 != null && !lwbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    iwbVar2.c.u0(true, true);
                    iwbVar2.c = null;
                }
                jn8 w2 = lwbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                fn6 fn6Var = lwbVar.E0;
                if (fn6Var != null) {
                    fn6Var.F((1.0f - lwbVar.Z) * lwbVar.Y);
                }
                if (lwbVar.z1) {
                    lwbVar.z1 = false;
                    lwbVar.n();
                    cn.h3(new tm8(lwbVar, (byte) 1), 30L);
                } else if (!yxa.S) {
                    if (lwbVar.x1 == null && lwbVar.w != null) {
                        ew9 ew9Var2 = new ew9(lwbVar.w.getContext(), lwbVar.s);
                        lwbVar.x1 = ew9Var2;
                        ew9Var2.setAlpha(0.0f);
                        lwbVar.w.addView(lwbVar.x1);
                    }
                    ew9 ew9Var3 = lwbVar.x1;
                    if (ew9Var3 != null) {
                        ew9Var3.setOnClickListener(new rxa(this, (byte) 22));
                        lwbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new ewb(this, (byte) 1)).start();
                    }
                    yxa.H(true);
                }
                lwbVar.U();
                lwbVar.M0.e();
                return;
        }
    }
}
