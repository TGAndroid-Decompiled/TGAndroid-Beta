package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class guc implements vd, duc, vz7, mxc {
    public final byte a;
    public final wuc b;

    public guc(wuc wucVar, byte b) {
        this.a = b;
        this.b = wucVar;
    }

    @Override
    public final void c(nxc nxcVar) {
        int i;
        byte b = this.a;
        wuc wucVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(wucVar.S0);
                    wucVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (wucVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        nxcVar.announceForAccessibility(hi6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    wucVar.q0 = wucVar.p0;
                    wucVar.y();
                    return;
                }
                return;
            default:
                bm.r(wucVar.S0);
                wucVar.R0 = false;
                if (wucVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    wucVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    wucVar.t();
                    return;
                }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        WindowInsets g = nddVar.g();
        wuc wucVar = this.b;
        wucVar.r0 = g;
        ((FrameLayout.LayoutParams) wucVar.j0.getLayoutParams()).bottomMargin = wucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) wucVar.f0.getLayoutParams()).bottomMargin = wucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) wucVar.I.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) wucVar.J.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) wucVar.L.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) wucVar.Y.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) wucVar.O.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) wucVar.E.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) wucVar.P.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) wucVar.S.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) wucVar.R.getLayoutParams()).topMargin = wucVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) wucVar.a0.getLayoutParams()).bottomMargin = wucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) wucVar.M0.getLayoutParams()).bottomMargin = wucVar.r0.getSystemWindowInsetBottom();
        wucVar.Z.setInsets(wucVar.r0);
        wucVar.a0.setInsets(wucVar.r0);
        wucVar.s.requestLayout();
        quc qucVar = wucVar.o0;
        if (qucVar != null) {
            qucVar.setBottomPadding(wucVar.r0.getSystemWindowInsetBottom());
        }
        return ndd.b;
    }
}
