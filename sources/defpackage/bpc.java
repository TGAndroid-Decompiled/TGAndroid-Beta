package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class bpc implements ed, yoc, uv7, isc {
    public final byte a;
    public final spc b;

    public bpc(spc spcVar, byte b) {
        this.a = b;
        this.b = spcVar;
    }

    @Override
    public final void c(jsc jscVar) {
        int i;
        byte b = this.a;
        spc spcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    gl.r(spcVar.S0);
                    spcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (spcVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        jscVar.announceForAccessibility(ve6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    spcVar.q0 = spcVar.p0;
                    spcVar.y();
                    return;
                }
                return;
            default:
                gl.r(spcVar.S0);
                spcVar.R0 = false;
                if (spcVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    spcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    spcVar.t();
                    return;
                }
        }
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        WindowInsets g = e8dVar.g();
        spc spcVar = this.b;
        spcVar.r0 = g;
        ((FrameLayout.LayoutParams) spcVar.j0.getLayoutParams()).bottomMargin = spcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) spcVar.f0.getLayoutParams()).bottomMargin = spcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) spcVar.I.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) spcVar.J.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) spcVar.L.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop() + gl.M(56.0f);
        ((FrameLayout.LayoutParams) spcVar.Y.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop() + gl.M(135.0f);
        ((FrameLayout.LayoutParams) spcVar.O.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop() + gl.M(17.0f);
        ((FrameLayout.LayoutParams) spcVar.E.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop() + gl.M(93.0f);
        ((FrameLayout.LayoutParams) spcVar.P.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) spcVar.S.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop() + gl.M(118.0f);
        ((FrameLayout.LayoutParams) spcVar.R.getLayoutParams()).topMargin = spcVar.r0.getSystemWindowInsetTop() + gl.M(380.0f);
        ((FrameLayout.LayoutParams) spcVar.a0.getLayoutParams()).bottomMargin = spcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) spcVar.M0.getLayoutParams()).bottomMargin = spcVar.r0.getSystemWindowInsetBottom();
        spcVar.Z.setInsets(spcVar.r0);
        spcVar.a0.setInsets(spcVar.r0);
        spcVar.s.requestLayout();
        mpc mpcVar = spcVar.o0;
        if (mpcVar != null) {
            mpcVar.setBottomPadding(spcVar.r0.getSystemWindowInsetBottom());
        }
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.b.u0.b();
    }
}
