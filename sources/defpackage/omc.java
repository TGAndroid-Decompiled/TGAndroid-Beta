package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class omc implements ed, lmc, it7, vpc {
    public final byte a;
    public final enc b;

    public omc(enc encVar, byte b) {
        this.a = b;
        this.b = encVar;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        WindowInsets g = i5dVar.g();
        enc encVar = this.b;
        encVar.r0 = g;
        ((FrameLayout.LayoutParams) encVar.j0.getLayoutParams()).bottomMargin = encVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) encVar.f0.getLayoutParams()).bottomMargin = encVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) encVar.I.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) encVar.J.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) encVar.L.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop() + gl.M(56.0f);
        ((FrameLayout.LayoutParams) encVar.Y.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop() + gl.M(135.0f);
        ((FrameLayout.LayoutParams) encVar.O.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop() + gl.M(17.0f);
        ((FrameLayout.LayoutParams) encVar.E.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop() + gl.M(93.0f);
        ((FrameLayout.LayoutParams) encVar.P.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) encVar.S.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop() + gl.M(118.0f);
        ((FrameLayout.LayoutParams) encVar.R.getLayoutParams()).topMargin = encVar.r0.getSystemWindowInsetTop() + gl.M(380.0f);
        ((FrameLayout.LayoutParams) encVar.a0.getLayoutParams()).bottomMargin = encVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) encVar.M0.getLayoutParams()).bottomMargin = encVar.r0.getSystemWindowInsetBottom();
        encVar.Z.setInsets(encVar.r0);
        encVar.a0.setInsets(encVar.r0);
        encVar.s.requestLayout();
        ymc ymcVar = encVar.o0;
        if (ymcVar != null) {
            ymcVar.setBottomPadding(encVar.r0.getSystemWindowInsetBottom());
        }
        return i5d.b;
    }

    @Override
    public final void c(wpc wpcVar) {
        int i;
        byte b = this.a;
        enc encVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (encVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        wpcVar.announceForAccessibility(sc6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    encVar.q0 = encVar.p0;
                    encVar.y();
                    return;
                }
                return;
            default:
                gl.r(encVar.S0);
                encVar.R0 = false;
                if (encVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    encVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    encVar.t();
                    return;
                }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        this.b.u0.b();
    }
}
