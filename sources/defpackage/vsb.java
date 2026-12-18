package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class vsb extends ic8 {
    public boolean h2;
    public final qtb i2;

    public vsb(qtb qtbVar, Context context, boolean z, File file, boolean z2, boolean z3, ptb ptbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, aqb aqbVar, int i3, int i4, h07 h07Var, tn0 tn0Var, y93 y93Var, f20 f20Var, gtb gtbVar) {
        super(context, z, file, z2, z3, ptbVar, activity, i, bitmap, bitmap2, i2, arrayList, aqbVar, i3, i4, h07Var, tn0Var, y93Var, f20Var, gtbVar);
        this.i2 = qtbVar;
    }

    @Override
    public final void B(boolean z) {
        qtb qtbVar = this.i2;
        qtbVar.s1.a(true, z, qtbVar.m0);
    }

    @Override
    public final void C() {
        qtb qtbVar = this.i2;
        qtbVar.z1.I0(false);
        qtbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = qtbVar.g1.animate().alpha(0.0f).setDuration(180L);
        i83 i83Var = i83.g;
        duration.setInterpolator(i83Var).start();
        if (qtbVar.k0 != 2) {
            qtbVar.c1.clearAnimation();
            qtbVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(i83Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        qtb qtbVar = this.i2;
        koc kocVar = qtbVar.t1;
        if (z) {
            kocVar.setVisibility(0);
            qtbVar.t1.setAlpha(0.0f);
            qtbVar.t1.clearAnimation();
            qtbVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(i83.g).start();
            return;
        }
        kocVar.a(false, z2);
        qtbVar.t1.clearAnimation();
        ViewPropertyAnimator interpolator = qtbVar.t1.animate().alpha(0.0f).withEndAction(new gb8(this, (byte) 1)).setDuration(180L).setInterpolator(i83.g);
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
        qtb qtbVar = this.i2;
        qtbVar.s1.b(qtbVar.g1.getText());
        b29 b29Var = qtbVar.s1;
        if (z && this.h2) {
            z2 = true;
        } else {
            z2 = false;
        }
        b29Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        ca4 ca4Var;
        if (!o()) {
            z = false;
        }
        qtb qtbVar = this.i2;
        qtbVar.g1.clearAnimation();
        ViewPropertyAnimator animate = qtbVar.g1.animate();
        float f2 = 0.0f;
        if (qtbVar.k0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        i83 i83Var = i83.g;
        duration.setInterpolator(i83Var).start();
        qtbVar.c1.clearAnimation();
        ViewPropertyAnimator animate2 = qtbVar.c1.animate();
        int i = qtbVar.k0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(i83Var).start();
        P0(false, z);
        if (z && (ca4Var = this.n0) != null) {
            v0(ca4Var);
        }
        N0();
        this.T1 = true;
        this.h2 = false;
    }

    @Override
    public final void f() {
        this.h2 = false;
        P0(o(), false);
        this.i2.s1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.h2 = true;
        this.i2.z1.I0(false);
        P0(false, false);
    }

    @Override
    public final void i0() {
        qtb qtbVar = this.i2;
        qtbVar.g1.f.l();
        qtbVar.l0(0, false, true);
        ca4 ca4Var = this.n0;
        if ((ca4Var instanceof b4c) && !this.o0) {
            b4c b4cVar = (b4c) ca4Var;
            if (b4cVar instanceof pe1) {
                pe1 pe1Var = (pe1) b4cVar;
                pe1Var.z();
                if (pe1Var.H0 == null) {
                    return;
                }
            }
            this.o0 = true;
            b4cVar.q();
            View focusedView = b4cVar.getFocusedView();
            focusedView.requestFocus();
            cm.H3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.i2.t1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        qtb qtbVar = this.i2;
        gtb gtbVar = qtbVar.b1;
        if (gtbVar != null) {
            gtbVar.x(6, z);
            ea1 ea1Var = qtbVar.n1;
            if (ea1Var != null) {
                ((zu8) ea1Var.c).a(qtbVar.b1.j(), true);
            }
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null) {
            htbVar.h0 = z;
            htbVar.P.b(z);
        }
    }

    @Override
    public final void x() {
        this.i2.z1.I0(false);
    }
}
