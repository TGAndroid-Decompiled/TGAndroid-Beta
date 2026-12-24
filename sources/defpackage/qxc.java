package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class qxc implements vd, nxc, l18, y0d {
    public final byte a;
    public final hyc b;

    public qxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        WindowInsets g = bhdVar.g();
        hyc hycVar = this.b;
        hycVar.r0 = g;
        ((FrameLayout.LayoutParams) hycVar.j0.getLayoutParams()).bottomMargin = hycVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) hycVar.f0.getLayoutParams()).bottomMargin = hycVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) hycVar.I.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) hycVar.J.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) hycVar.L.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) hycVar.Y.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) hycVar.O.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) hycVar.E.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) hycVar.P.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) hycVar.S.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) hycVar.R.getLayoutParams()).topMargin = hycVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) hycVar.a0.getLayoutParams()).bottomMargin = hycVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) hycVar.M0.getLayoutParams()).bottomMargin = hycVar.r0.getSystemWindowInsetBottom();
        hycVar.Z.setInsets(hycVar.r0);
        hycVar.a0.setInsets(hycVar.r0);
        hycVar.s.requestLayout();
        byc bycVar = hycVar.o0;
        if (bycVar != null) {
            bycVar.setBottomPadding(hycVar.r0.getSystemWindowInsetBottom());
        }
        return bhd.b;
    }

    @Override
    public final void c(z0d z0dVar) {
        int i;
        byte b = this.a;
        hyc hycVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (hycVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        z0dVar.announceForAccessibility(wi6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    hycVar.q0 = hycVar.p0;
                    hycVar.y();
                    return;
                }
                return;
            default:
                bm.r(hycVar.S0);
                hycVar.R0 = false;
                if (hycVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    hycVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    hycVar.t();
                    return;
                }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        this.b.u0.b();
    }
}
