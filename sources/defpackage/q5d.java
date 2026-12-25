package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class q5d implements we, n5d, a78, a9d {
    public final byte a;
    public final h6d b;

    public q5d(h6d h6dVar, byte b) {
        this.a = b;
        this.b = h6dVar;
    }

    @Override
    public final void c(b9d b9dVar) {
        int i;
        byte b = this.a;
        h6d h6dVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    cn.r(h6dVar.V0);
                    h6dVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (h6dVar.z0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        b9dVar.announceForAccessibility(uo6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    h6dVar.t0 = h6dVar.s0;
                    h6dVar.y();
                    return;
                }
                return;
            default:
                cn.r(h6dVar.V0);
                h6dVar.U0 = false;
                if (h6dVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    h6dVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    h6dVar.t();
                    return;
                }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        this.b.x0.b();
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        WindowInsets g = ipdVar.g();
        h6d h6dVar = this.b;
        h6dVar.u0 = g;
        ((FrameLayout.LayoutParams) h6dVar.m0.getLayoutParams()).bottomMargin = h6dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) h6dVar.i0.getLayoutParams()).bottomMargin = h6dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) h6dVar.L.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) h6dVar.M.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) h6dVar.O.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop() + cn.M(56.0f);
        ((FrameLayout.LayoutParams) h6dVar.b0.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop() + cn.M(135.0f);
        ((FrameLayout.LayoutParams) h6dVar.R.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop() + cn.M(17.0f);
        ((FrameLayout.LayoutParams) h6dVar.H.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop() + cn.M(93.0f);
        ((FrameLayout.LayoutParams) h6dVar.S.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) h6dVar.V.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop() + cn.M(118.0f);
        ((FrameLayout.LayoutParams) h6dVar.U.getLayoutParams()).topMargin = h6dVar.u0.getSystemWindowInsetTop() + cn.M(380.0f);
        ((FrameLayout.LayoutParams) h6dVar.d0.getLayoutParams()).bottomMargin = h6dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) h6dVar.P0.getLayoutParams()).bottomMargin = h6dVar.u0.getSystemWindowInsetBottom();
        h6dVar.c0.setInsets(h6dVar.u0);
        h6dVar.d0.setInsets(h6dVar.u0);
        h6dVar.s.requestLayout();
        b6d b6dVar = h6dVar.r0;
        if (b6dVar != null) {
            b6dVar.setBottomPadding(h6dVar.u0.getSystemWindowInsetBottom());
        }
        return ipd.b;
    }
}
