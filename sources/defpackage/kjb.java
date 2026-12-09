package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class kjb extends y48 {
    public boolean d2;
    public final gkb e2;

    public kjb(gkb gkbVar, Context context, boolean z, File file, boolean z2, boolean z3, fkb fkbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, pgb pgbVar, int i3, int i4, zt6 zt6Var, bn0 bn0Var, g83 g83Var, w10 w10Var, vjb vjbVar) {
        super(context, z, file, z2, z3, fkbVar, activity, i, bitmap, bitmap2, i2, arrayList, pgbVar, i3, i4, zt6Var, bn0Var, g83Var, w10Var, vjbVar);
        this.e2 = gkbVar;
    }

    @Override
    public final void B(boolean z) {
        gkb gkbVar = this.e2;
        gkbVar.p1.a(true, z, gkbVar.j0);
    }

    @Override
    public final void C() {
        gkb gkbVar = this.e2;
        gkbVar.w1.I0(false);
        gkbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = gkbVar.d1.animate().alpha(0.0f).setDuration(180L);
        t63 t63Var = t63.g;
        duration.setInterpolator(t63Var).start();
        if (gkbVar.h0 != 2) {
            gkbVar.Z0.clearAnimation();
            gkbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(t63Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        gkb gkbVar = this.e2;
        wdc wdcVar = gkbVar.q1;
        if (z) {
            wdcVar.setVisibility(0);
            gkbVar.q1.setAlpha(0.0f);
            gkbVar.q1.clearAnimation();
            gkbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(t63.g).start();
            return;
        }
        wdcVar.a(false, z2);
        gkbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = gkbVar.q1.animate().alpha(0.0f).withEndAction(new v38(this, (byte) 1)).setDuration(180L).setInterpolator(t63.g);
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
        gkb gkbVar = this.e2;
        gkbVar.p1.b(gkbVar.d1.getText());
        mu8 mu8Var = gkbVar.p1;
        if (z && this.d2) {
            z2 = true;
        } else {
            z2 = false;
        }
        mu8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        r64 r64Var;
        if (!o()) {
            z = false;
        }
        gkb gkbVar = this.e2;
        gkbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = gkbVar.d1.animate();
        float f2 = 0.0f;
        if (gkbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        t63 t63Var = t63.g;
        duration.setInterpolator(t63Var).start();
        gkbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = gkbVar.Z0.animate();
        int i = gkbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(t63Var).start();
        P0(false, z);
        if (z && (r64Var = this.j0) != null) {
            v0(r64Var);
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
        gkb gkbVar = this.e2;
        gkbVar.d1.f.l();
        gkbVar.l0(0, false, true);
        r64 r64Var = this.j0;
        if ((r64Var instanceof gub) && !this.k0) {
            gub gubVar = (gub) r64Var;
            if (gubVar instanceof vd1) {
                vd1 vd1Var = (vd1) gubVar;
                vd1Var.z();
                if (vd1Var.E0 == null) {
                    return;
                }
            }
            this.k0 = true;
            gubVar.q();
            View focusedView = gubVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.e2.q1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        gkb gkbVar = this.e2;
        vjb vjbVar = gkbVar.Y0;
        if (vjbVar != null) {
            vjbVar.x(6, z);
            k91 k91Var = gkbVar.k1;
            if (k91Var != null) {
                ((nn8) k91Var.c).a(gkbVar.Y0.j(), true);
            }
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null) {
            wjbVar.e0 = z;
            wjbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.e2.w1.I0(false);
    }
}
