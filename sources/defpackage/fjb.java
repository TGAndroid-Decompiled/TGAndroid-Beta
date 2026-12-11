package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class fjb extends m48 {
    public boolean d2;
    public final bkb e2;

    public fjb(bkb bkbVar, Context context, boolean z, File file, boolean z2, boolean z3, akb akbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kgb kgbVar, int i3, int i4, nt6 nt6Var, cn0 cn0Var, e83 e83Var, v10 v10Var, qjb qjbVar) {
        super(context, z, file, z2, z3, akbVar, activity, i, bitmap, bitmap2, i2, arrayList, kgbVar, i3, i4, nt6Var, cn0Var, e83Var, v10Var, qjbVar);
        this.e2 = bkbVar;
    }

    @Override
    public final void B(boolean z) {
        bkb bkbVar = this.e2;
        bkbVar.p1.a(true, z, bkbVar.j0);
    }

    @Override
    public final void C() {
        bkb bkbVar = this.e2;
        bkbVar.w1.I0(false);
        bkbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = bkbVar.d1.animate().alpha(0.0f).setDuration(180L);
        r63 r63Var = r63.g;
        duration.setInterpolator(r63Var).start();
        if (bkbVar.h0 != 2) {
            bkbVar.Z0.clearAnimation();
            bkbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(r63Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        bkb bkbVar = this.e2;
        rdc rdcVar = bkbVar.q1;
        if (z) {
            rdcVar.setVisibility(0);
            bkbVar.q1.setAlpha(0.0f);
            bkbVar.q1.clearAnimation();
            bkbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(r63.g).start();
            return;
        }
        rdcVar.a(false, z2);
        bkbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = bkbVar.q1.animate().alpha(0.0f).withEndAction(new j38(this, (byte) 1)).setDuration(180L).setInterpolator(r63.g);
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
        bkb bkbVar = this.e2;
        bkbVar.p1.b(bkbVar.d1.getText());
        cu8 cu8Var = bkbVar.p1;
        if (z && this.d2) {
            z2 = true;
        } else {
            z2 = false;
        }
        cu8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        p64 p64Var;
        if (!o()) {
            z = false;
        }
        bkb bkbVar = this.e2;
        bkbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = bkbVar.d1.animate();
        float f2 = 0.0f;
        if (bkbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        r63 r63Var = r63.g;
        duration.setInterpolator(r63Var).start();
        bkbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = bkbVar.Z0.animate();
        int i = bkbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(r63Var).start();
        P0(false, z);
        if (z && (p64Var = this.j0) != null) {
            v0(p64Var);
        }
        N0();
        this.P1 = true;
        this.d2 = false;
    }

    @Override
    public final void f() {
        this.d2 = false;
        P0(o(), false);
        this.e2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.d2 = true;
        this.e2.w1.I0(false);
        P0(false, false);
    }

    @Override
    public final void i0() {
        bkb bkbVar = this.e2;
        bkbVar.d1.f.l();
        bkbVar.l0(0, false, true);
        p64 p64Var = this.j0;
        if ((p64Var instanceof bub) && !this.k0) {
            bub bubVar = (bub) p64Var;
            if (bubVar instanceof vd1) {
                vd1 vd1Var = (vd1) bubVar;
                vd1Var.z();
                if (vd1Var.E0 == null) {
                    return;
                }
            }
            this.k0 = true;
            bubVar.q();
            View focusedView = bubVar.getFocusedView();
            focusedView.requestFocus();
            am.H3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.e2.q1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        bkb bkbVar = this.e2;
        qjb qjbVar = bkbVar.Y0;
        if (qjbVar != null) {
            qjbVar.x(6, z);
            k91 k91Var = bkbVar.k1;
            if (k91Var != null) {
                ((dn8) k91Var.c).a(bkbVar.Y0.j(), true);
            }
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null) {
            rjbVar.e0 = z;
            rjbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.e2.w1.I0(false);
    }
}
