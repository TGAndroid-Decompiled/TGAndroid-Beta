package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class dlb extends u58 {
    public boolean e2;
    public final zlb f2;

    public dlb(zlb zlbVar, Context context, boolean z, File file, boolean z2, boolean z3, ylb ylbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, iib iibVar, int i3, int i4, nu6 nu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, olb olbVar) {
        super(context, z, file, z2, z3, ylbVar, activity, i, bitmap, bitmap2, i2, arrayList, iibVar, i3, i4, nu6Var, cn0Var, s83Var, v10Var, olbVar);
        this.f2 = zlbVar;
    }

    @Override
    public final void B(boolean z) {
        zlb zlbVar = this.f2;
        zlbVar.p1.a(true, z, zlbVar.j0);
    }

    @Override
    public final void C() {
        zlb zlbVar = this.f2;
        zlbVar.w1.I0(false);
        zlbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = zlbVar.d1.animate().alpha(0.0f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        if (zlbVar.h0 != 2) {
            zlbVar.Z0.clearAnimation();
            zlbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        zlb zlbVar = this.f2;
        vfc vfcVar = zlbVar.q1;
        if (z) {
            vfcVar.setVisibility(0);
            zlbVar.q1.setAlpha(0.0f);
            zlbVar.q1.clearAnimation();
            zlbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
            return;
        }
        vfcVar.a(false, z2);
        zlbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = zlbVar.q1.animate().alpha(0.0f).withEndAction(new t48(this, (byte) 1)).setDuration(180L).setInterpolator(f73.g);
        if (z2) {
            j = 500;
        } else {
            j = 0;
        }
        interpolator.setStartDelay(j).start();
    }

    @Override
    public final void d(boolean z) {
        boolean z2;
        zlb zlbVar = this.f2;
        zlbVar.p1.b(zlbVar.d1.getText());
        iv8 iv8Var = zlbVar.p1;
        if (z && this.e2) {
            z2 = true;
        } else {
            z2 = false;
        }
        iv8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        h74 h74Var;
        if (!o()) {
            z = false;
        }
        zlb zlbVar = this.f2;
        zlbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = zlbVar.d1.animate();
        float f2 = 0.0f;
        if (zlbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        zlbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = zlbVar.Z0.animate();
        int i = zlbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(f73Var).start();
        P0(false, z);
        if (z && (h74Var = this.k0) != null) {
            v0(h74Var);
        }
        N0();
        this.Q1 = true;
        this.e2 = false;
    }

    @Override
    public final void f() {
        this.e2 = false;
        P0(o(), false);
        this.f2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.e2 = true;
        this.f2.w1.I0(false);
        P0(false, false);
    }

    @Override
    public final void i0() {
        zlb zlbVar = this.f2;
        zlbVar.d1.f.l();
        zlbVar.l0(0, false, true);
        h74 h74Var = this.k0;
        if ((h74Var instanceof awb) && !this.l0) {
            awb awbVar = (awb) h74Var;
            if (awbVar instanceof yd1) {
                yd1 yd1Var = (yd1) awbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.l0 = true;
            awbVar.q();
            View focusedView = awbVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.f2.q1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        zlb zlbVar = this.f2;
        olb olbVar = zlbVar.Y0;
        if (olbVar != null) {
            olbVar.x(6, z);
            n91 n91Var = zlbVar.k1;
            if (n91Var != null) {
                ((jo8) n91Var.c).a(zlbVar.Y0.j(), true);
            }
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null) {
            plbVar.e0 = z;
            plbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.f2.w1.I0(false);
    }
}
