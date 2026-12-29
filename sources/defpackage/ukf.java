package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class ukf implements re, rkf, t18, znf {
    public final byte a;
    public final jlf b;

    public ukf(jlf jlfVar, byte b) {
        this.a = b;
        this.b = jlfVar;
    }

    @Override
    public final void b(aof aofVar) {
        int i;
        byte b = this.a;
        jlf jlfVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    nm.r(jlfVar.V0);
                    jlfVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (jlfVar.z0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        aofVar.announceForAccessibility(fj6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    jlfVar.t0 = jlfVar.s0;
                    jlfVar.y();
                    return;
                }
                return;
            default:
                nm.r(jlfVar.V0);
                jlfVar.U0 = false;
                if (jlfVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    jlfVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    jlfVar.t();
                    return;
                }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.b.x0.b();
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        WindowInsets g = b4gVar.g();
        jlf jlfVar = this.b;
        jlfVar.u0 = g;
        ((FrameLayout.LayoutParams) jlfVar.m0.getLayoutParams()).bottomMargin = jlfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) jlfVar.i0.getLayoutParams()).bottomMargin = jlfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) jlfVar.L.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) jlfVar.M.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) jlfVar.O.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop() + nm.M(56.0f);
        ((FrameLayout.LayoutParams) jlfVar.b0.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop() + nm.M(135.0f);
        ((FrameLayout.LayoutParams) jlfVar.R.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop() + nm.M(17.0f);
        ((FrameLayout.LayoutParams) jlfVar.H.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop() + nm.M(93.0f);
        ((FrameLayout.LayoutParams) jlfVar.S.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) jlfVar.V.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop() + nm.M(118.0f);
        ((FrameLayout.LayoutParams) jlfVar.U.getLayoutParams()).topMargin = jlfVar.u0.getSystemWindowInsetTop() + nm.M(380.0f);
        ((FrameLayout.LayoutParams) jlfVar.d0.getLayoutParams()).bottomMargin = jlfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) jlfVar.P0.getLayoutParams()).bottomMargin = jlfVar.u0.getSystemWindowInsetBottom();
        jlfVar.c0.setInsets(jlfVar.u0);
        jlfVar.d0.setInsets(jlfVar.u0);
        jlfVar.s.requestLayout();
        flf flfVar = jlfVar.r0;
        if (flfVar != null) {
            flfVar.setBottomPadding(jlfVar.u0.getSystemWindowInsetBottom());
        }
        return b4g.b;
    }
}
