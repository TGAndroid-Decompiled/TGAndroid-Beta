package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class bnb extends l78 {
    public boolean g2;
    public final xnb h2;

    public bnb(xnb xnbVar, Context context, boolean z, File file, boolean z2, boolean z3, wnb wnbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, hkb hkbVar, int i3, int i4, ov6 ov6Var, an0 an0Var, n83 n83Var, v10 v10Var, nnb nnbVar) {
        super(context, z, file, z2, z3, wnbVar, activity, i, bitmap, bitmap2, i2, arrayList, hkbVar, i3, i4, ov6Var, an0Var, n83Var, v10Var, nnbVar);
        this.h2 = xnbVar;
    }

    @Override
    public final void B(boolean z) {
        xnb xnbVar = this.h2;
        xnbVar.p1.a(true, z, xnbVar.j0);
    }

    @Override
    public final void C() {
        xnb xnbVar = this.h2;
        xnbVar.w1.I0(false);
        xnbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = xnbVar.d1.animate().alpha(0.0f).setDuration(180L);
        a73 a73Var = a73.g;
        duration.setInterpolator(a73Var).start();
        if (xnbVar.h0 != 2) {
            xnbVar.Z0.clearAnimation();
            xnbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(a73Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        xnb xnbVar = this.h2;
        kic kicVar = xnbVar.q1;
        if (z) {
            kicVar.setVisibility(0);
            xnbVar.q1.setAlpha(0.0f);
            xnbVar.q1.clearAnimation();
            xnbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(a73.g).start();
            return;
        }
        kicVar.a(false, z2);
        xnbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = xnbVar.q1.animate().alpha(0.0f).withEndAction(new i68(this, (byte) 1)).setDuration(180L).setInterpolator(a73.g);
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
        xnb xnbVar = this.h2;
        xnbVar.p1.b(xnbVar.d1.getText());
        zw8 zw8Var = xnbVar.p1;
        if (z && this.g2) {
            z2 = true;
        } else {
            z2 = false;
        }
        zw8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        e74 e74Var;
        if (!o()) {
            z = false;
        }
        xnb xnbVar = this.h2;
        xnbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = xnbVar.d1.animate();
        float f2 = 0.0f;
        if (xnbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        a73 a73Var = a73.g;
        duration.setInterpolator(a73Var).start();
        xnbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = xnbVar.Z0.animate();
        int i = xnbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(a73Var).start();
        P0(false, z);
        if (z && (e74Var = this.k0) != null) {
            v0(e74Var);
        }
        N0();
        this.S1 = true;
        this.g2 = false;
    }

    @Override
    public final void f() {
        this.g2 = false;
        P0(o(), false);
        this.h2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.g2 = true;
        this.h2.w1.I0(false);
        P0(false, false);
    }

    @Override
    public final void i0() {
        xnb xnbVar = this.h2;
        xnbVar.d1.f.l();
        xnbVar.l0(0, false, true);
        e74 e74Var = this.k0;
        if ((e74Var instanceof hyb) && !this.l0) {
            hyb hybVar = (hyb) e74Var;
            if (hybVar instanceof vd1) {
                vd1 vd1Var = (vd1) hybVar;
                vd1Var.z();
                if (vd1Var.E0 == null) {
                    return;
                }
            }
            this.l0 = true;
            hybVar.q();
            View focusedView = hybVar.getFocusedView();
            focusedView.requestFocus();
            bm.I3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.h2.q1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        xnb xnbVar = this.h2;
        nnb nnbVar = xnbVar.Y0;
        if (nnbVar != null) {
            nnbVar.x(6, z);
            k91 k91Var = xnbVar.k1;
            if (k91Var != null) {
                ((zp8) k91Var.c).a(xnbVar.Y0.j(), true);
            }
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            onbVar.e0 = z;
            onbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.h2.w1.I0(false);
    }
}
