package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class blb extends s58 {
    public boolean e2;
    public final xlb f2;

    public blb(xlb xlbVar, Context context, boolean z, File file, boolean z2, boolean z3, wlb wlbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, gib gibVar, int i3, int i4, lu6 lu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, mlb mlbVar) {
        super(context, z, file, z2, z3, wlbVar, activity, i, bitmap, bitmap2, i2, arrayList, gibVar, i3, i4, lu6Var, cn0Var, s83Var, v10Var, mlbVar);
        this.f2 = xlbVar;
    }

    @Override
    public final void B(boolean z) {
        xlb xlbVar = this.f2;
        xlbVar.p1.a(true, z, xlbVar.j0);
    }

    @Override
    public final void C() {
        xlb xlbVar = this.f2;
        xlbVar.w1.I0(false);
        xlbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = xlbVar.d1.animate().alpha(0.0f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        if (xlbVar.h0 != 2) {
            xlbVar.Z0.clearAnimation();
            xlbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        xlb xlbVar = this.f2;
        tfc tfcVar = xlbVar.q1;
        if (z) {
            tfcVar.setVisibility(0);
            xlbVar.q1.setAlpha(0.0f);
            xlbVar.q1.clearAnimation();
            xlbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
            return;
        }
        tfcVar.a(false, z2);
        xlbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = xlbVar.q1.animate().alpha(0.0f).withEndAction(new r48(this, (byte) 1)).setDuration(180L).setInterpolator(f73.g);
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
        xlb xlbVar = this.f2;
        xlbVar.p1.b(xlbVar.d1.getText());
        gv8 gv8Var = xlbVar.p1;
        if (z && this.e2) {
            z2 = true;
        } else {
            z2 = false;
        }
        gv8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        h74 h74Var;
        if (!o()) {
            z = false;
        }
        xlb xlbVar = this.f2;
        xlbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = xlbVar.d1.animate();
        float f2 = 0.0f;
        if (xlbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        xlbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = xlbVar.Z0.animate();
        int i = xlbVar.h0;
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
        xlb xlbVar = this.f2;
        xlbVar.d1.f.l();
        xlbVar.l0(0, false, true);
        h74 h74Var = this.k0;
        if ((h74Var instanceof yvb) && !this.l0) {
            yvb yvbVar = (yvb) h74Var;
            if (yvbVar instanceof yd1) {
                yd1 yd1Var = (yd1) yvbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.l0 = true;
            yvbVar.q();
            View focusedView = yvbVar.getFocusedView();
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
        xlb xlbVar = this.f2;
        mlb mlbVar = xlbVar.Y0;
        if (mlbVar != null) {
            mlbVar.x(6, z);
            n91 n91Var = xlbVar.k1;
            if (n91Var != null) {
                ((ho8) n91Var.c).a(xlbVar.Y0.j(), true);
            }
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null) {
            nlbVar.e0 = z;
            nlbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.f2.w1.I0(false);
    }
}
