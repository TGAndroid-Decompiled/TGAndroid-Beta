package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class epc implements ed, bpc, vv7, ksc {
    public final byte a;
    public final vpc b;

    public epc(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override
    public final void c(lsc lscVar) {
        int i;
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    gl.r(vpcVar.S0);
                    vpcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (vpcVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        lscVar.announceForAccessibility(ue6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    vpcVar.q0 = vpcVar.p0;
                    vpcVar.y();
                    return;
                }
                return;
            default:
                gl.r(vpcVar.S0);
                vpcVar.R0 = false;
                if (vpcVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    vpcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    vpcVar.t();
                    return;
                }
        }
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        WindowInsets g = f8dVar.g();
        vpc vpcVar = this.b;
        vpcVar.r0 = g;
        ((FrameLayout.LayoutParams) vpcVar.j0.getLayoutParams()).bottomMargin = vpcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) vpcVar.f0.getLayoutParams()).bottomMargin = vpcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) vpcVar.I.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) vpcVar.J.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) vpcVar.L.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop() + gl.M(56.0f);
        ((FrameLayout.LayoutParams) vpcVar.Y.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop() + gl.M(135.0f);
        ((FrameLayout.LayoutParams) vpcVar.O.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop() + gl.M(17.0f);
        ((FrameLayout.LayoutParams) vpcVar.E.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop() + gl.M(93.0f);
        ((FrameLayout.LayoutParams) vpcVar.P.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) vpcVar.S.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop() + gl.M(118.0f);
        ((FrameLayout.LayoutParams) vpcVar.R.getLayoutParams()).topMargin = vpcVar.r0.getSystemWindowInsetTop() + gl.M(380.0f);
        ((FrameLayout.LayoutParams) vpcVar.a0.getLayoutParams()).bottomMargin = vpcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) vpcVar.M0.getLayoutParams()).bottomMargin = vpcVar.r0.getSystemWindowInsetBottom();
        vpcVar.Z.setInsets(vpcVar.r0);
        vpcVar.a0.setInsets(vpcVar.r0);
        vpcVar.s.requestLayout();
        ppc ppcVar = vpcVar.o0;
        if (ppcVar != null) {
            ppcVar.setBottomPadding(vpcVar.r0.getSystemWindowInsetBottom());
        }
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.b.u0.b();
    }
}
