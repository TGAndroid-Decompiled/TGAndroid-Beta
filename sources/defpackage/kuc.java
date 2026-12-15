package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class kuc implements vd, huc, yz7, rxc {
    public final byte a;
    public final avc b;

    public kuc(avc avcVar, byte b) {
        this.a = b;
        this.b = avcVar;
    }

    @Override
    public final void c(sxc sxcVar) {
        int i;
        byte b = this.a;
        avc avcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(avcVar.S0);
                    avcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (avcVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        sxcVar.announceForAccessibility(ki6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    avcVar.q0 = avcVar.p0;
                    avcVar.y();
                    return;
                }
                return;
            default:
                bm.r(avcVar.S0);
                avcVar.R0 = false;
                if (avcVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    avcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    avcVar.t();
                    return;
                }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        WindowInsets g = rddVar.g();
        avc avcVar = this.b;
        avcVar.r0 = g;
        ((FrameLayout.LayoutParams) avcVar.j0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) avcVar.f0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) avcVar.I.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) avcVar.J.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) avcVar.L.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) avcVar.Y.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) avcVar.O.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) avcVar.E.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) avcVar.P.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) avcVar.S.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) avcVar.R.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) avcVar.a0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) avcVar.M0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        avcVar.Z.setInsets(avcVar.r0);
        avcVar.a0.setInsets(avcVar.r0);
        avcVar.s.requestLayout();
        uuc uucVar = avcVar.o0;
        if (uucVar != null) {
            uucVar.setBottomPadding(avcVar.r0.getSystemWindowInsetBottom());
        }
        return rdd.b;
    }
}
