package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class iuc implements vd, fuc, wz7, pxc {
    public final byte a;
    public final yuc b;

    public iuc(yuc yucVar, byte b) {
        this.a = b;
        this.b = yucVar;
    }

    @Override
    public final void c(qxc qxcVar) {
        int i;
        byte b = this.a;
        yuc yucVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (yucVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        qxcVar.announceForAccessibility(ii6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    yucVar.q0 = yucVar.p0;
                    yucVar.y();
                    return;
                }
                return;
            default:
                bm.r(yucVar.S0);
                yucVar.R0 = false;
                if (yucVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    yucVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    yucVar.t();
                    return;
                }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        WindowInsets g = pddVar.g();
        yuc yucVar = this.b;
        yucVar.r0 = g;
        ((FrameLayout.LayoutParams) yucVar.j0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yucVar.f0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yucVar.I.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yucVar.J.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yucVar.L.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) yucVar.Y.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) yucVar.O.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) yucVar.E.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) yucVar.P.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yucVar.S.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) yucVar.R.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) yucVar.a0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yucVar.M0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        yucVar.Z.setInsets(yucVar.r0);
        yucVar.a0.setInsets(yucVar.r0);
        yucVar.s.requestLayout();
        suc sucVar = yucVar.o0;
        if (sucVar != null) {
            sucVar.setBottomPadding(yucVar.r0.getSystemWindowInsetBottom());
        }
        return pdd.b;
    }
}
