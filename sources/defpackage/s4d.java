package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class s4d implements wd, p4d, i68, a8d {
    public final byte a;
    public final i5d b;

    public s4d(i5d i5dVar, byte b) {
        this.a = b;
        this.b = i5dVar;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        WindowInsets g = codVar.g();
        i5d i5dVar = this.b;
        i5dVar.u0 = g;
        ((FrameLayout.LayoutParams) i5dVar.m0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) i5dVar.i0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) i5dVar.L.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) i5dVar.M.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) i5dVar.O.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(56.0f);
        ((FrameLayout.LayoutParams) i5dVar.b0.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(135.0f);
        ((FrameLayout.LayoutParams) i5dVar.R.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(17.0f);
        ((FrameLayout.LayoutParams) i5dVar.H.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(93.0f);
        ((FrameLayout.LayoutParams) i5dVar.S.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) i5dVar.V.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(118.0f);
        ((FrameLayout.LayoutParams) i5dVar.U.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(380.0f);
        ((FrameLayout.LayoutParams) i5dVar.d0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) i5dVar.P0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        i5dVar.c0.setInsets(i5dVar.u0);
        i5dVar.d0.setInsets(i5dVar.u0);
        i5dVar.s.requestLayout();
        c5d c5dVar = i5dVar.r0;
        if (c5dVar != null) {
            c5dVar.setBottomPadding(i5dVar.u0.getSystemWindowInsetBottom());
        }
        return cod.b;
    }

    @Override
    public final void c(b8d b8dVar) {
        int i;
        byte b = this.a;
        i5d i5dVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (i5dVar.z0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        b8dVar.announceForAccessibility(on6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    i5dVar.t0 = i5dVar.s0;
                    i5dVar.y();
                    return;
                }
                return;
            default:
                cm.r(i5dVar.V0);
                i5dVar.U0 = false;
                if (i5dVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    i5dVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    i5dVar.t();
                    return;
                }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.b.x0.b();
    }
}
