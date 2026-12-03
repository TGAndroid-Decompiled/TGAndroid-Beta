package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class rgb extends b28 {
    public boolean x2;
    public final nhb y2;

    public rgb(nhb nhbVar, Context context, boolean z, File file, boolean z2, boolean z3, mhb mhbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, vdb vdbVar, int i3, int i4, cs6 cs6Var, qm0 qm0Var, w73 w73Var, l10 l10Var, chb chbVar) {
        super(context, z, file, z2, z3, mhbVar, activity, i, bitmap, bitmap2, i2, arrayList, vdbVar, i3, i4, cs6Var, qm0Var, w73Var, l10Var, chbVar);
        this.y2 = nhbVar;
    }

    @Override
    public final void A0(boolean z) {
        nhb nhbVar = this.y2;
        chb chbVar = nhbVar.Y0;
        if (chbVar != null) {
            chbVar.x(6, z);
            y81 y81Var = nhbVar.k1;
            if (y81Var != null) {
                ((rk8) y81Var.c).a(nhbVar.Y0.j(), true);
            }
        }
        dhb dhbVar = nhbVar.d1;
        if (dhbVar != null) {
            dhbVar.e0 = z;
            dhbVar.M.b(z);
        }
    }

    @Override
    public final void B(boolean z) {
        nhb nhbVar = this.y2;
        nhbVar.p1.a(true, z, nhbVar.j0);
    }

    @Override
    public final void C() {
        nhb nhbVar = this.y2;
        nhbVar.w1.P0(false);
        nhbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = nhbVar.d1.animate().alpha(0.0f).setDuration(180L);
        j63 j63Var = j63.g;
        duration.setInterpolator(j63Var).start();
        if (nhbVar.h0 != 2) {
            nhbVar.Z0.clearAnimation();
            nhbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(j63Var).start();
        }
        W0(o(), false);
    }

    public final void W0(boolean z, boolean z2) {
        long j;
        nhb nhbVar = this.y2;
        hbc hbcVar = nhbVar.q1;
        if (z) {
            hbcVar.setVisibility(0);
            nhbVar.q1.setAlpha(0.0f);
            nhbVar.q1.clearAnimation();
            nhbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.g).start();
            return;
        }
        hbcVar.a(false, z2);
        nhbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = nhbVar.q1.animate().alpha(0.0f).withEndAction(new a18(this, (byte) 1)).setDuration(180L).setInterpolator(j63.g);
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
        nhb nhbVar = this.y2;
        nhbVar.p1.b(nhbVar.d1.getText());
        pr8 pr8Var = nhbVar.p1;
        if (z && this.x2) {
            z2 = true;
        } else {
            z2 = false;
        }
        pr8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        j64 j64Var;
        if (!o()) {
            z = false;
        }
        nhb nhbVar = this.y2;
        nhbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = nhbVar.d1.animate();
        float f2 = 0.0f;
        if (nhbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        j63 j63Var = j63.g;
        duration.setInterpolator(j63Var).start();
        nhbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = nhbVar.Z0.animate();
        int i = nhbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(j63Var).start();
        W0(false, z);
        if (z && (j64Var = this.D0) != null) {
            D0(j64Var);
        }
        U0();
        this.j2 = true;
        this.x2 = false;
    }

    @Override
    public final void f() {
        this.x2 = false;
        W0(o(), false);
        this.y2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.x2 = true;
        this.y2.w1.P0(false);
        W0(false, false);
    }

    @Override
    public final void j(boolean z) {
        this.y2.q1.a(z, false);
    }

    @Override
    public final void q0() {
        nhb nhbVar = this.y2;
        nhbVar.d1.f.l();
        nhbVar.l0(0, false, true);
        j64 j64Var = this.D0;
        if ((j64Var instanceof prb) && !this.E0) {
            prb prbVar = (prb) j64Var;
            if (prbVar instanceof kd1) {
                kd1 kd1Var = (kd1) prbVar;
                kd1Var.z();
                if (kd1Var.E0 == null) {
                    return;
                }
            }
            this.E0 = true;
            prbVar.q();
            View focusedView = prbVar.getFocusedView();
            focusedView.requestFocus();
            ol.F3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.y2.w1.P0(false);
    }
}
