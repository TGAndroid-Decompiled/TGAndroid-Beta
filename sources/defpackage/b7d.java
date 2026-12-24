package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class b7d implements we, y6d, x78, mad {
    public final byte a;
    public final r7d b;

    public b7d(r7d r7dVar, byte b) {
        this.a = b;
        this.b = r7dVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        WindowInsets g = rqdVar.g();
        r7d r7dVar = this.b;
        r7dVar.u0 = g;
        ((FrameLayout.LayoutParams) r7dVar.m0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) r7dVar.i0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) r7dVar.L.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) r7dVar.M.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) r7dVar.O.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(56.0f);
        ((FrameLayout.LayoutParams) r7dVar.b0.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(135.0f);
        ((FrameLayout.LayoutParams) r7dVar.R.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(17.0f);
        ((FrameLayout.LayoutParams) r7dVar.H.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(93.0f);
        ((FrameLayout.LayoutParams) r7dVar.S.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) r7dVar.V.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(118.0f);
        ((FrameLayout.LayoutParams) r7dVar.U.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(380.0f);
        ((FrameLayout.LayoutParams) r7dVar.d0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) r7dVar.P0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        r7dVar.c0.setInsets(r7dVar.u0);
        r7dVar.d0.setInsets(r7dVar.u0);
        r7dVar.s.requestLayout();
        l7d l7dVar = r7dVar.r0;
        if (l7dVar != null) {
            l7dVar.setBottomPadding(r7dVar.u0.getSystemWindowInsetBottom());
        }
        return rqd.b;
    }

    @Override
    public final void c(nad nadVar) {
        int i;
        byte b = this.a;
        r7d r7dVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (r7dVar.z0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        nadVar.announceForAccessibility(xo6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    r7dVar.t0 = r7dVar.s0;
                    r7dVar.y();
                    return;
                }
                return;
            default:
                cn.r(r7dVar.V0);
                r7dVar.U0 = false;
                if (r7dVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    r7dVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    r7dVar.t();
                    return;
                }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        this.b.x0.b();
    }
}
