package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class fib extends j38 {
    public boolean x2;
    public final bjb y2;

    public fib(bjb bjbVar, Context context, boolean z, File file, boolean z2, boolean z3, ajb ajbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, lfb lfbVar, int i3, int i4, os6 os6Var, rm0 rm0Var, w73 w73Var, m10 m10Var, qib qibVar) {
        super(context, z, file, z2, z3, ajbVar, activity, i, bitmap, bitmap2, i2, arrayList, lfbVar, i3, i4, os6Var, rm0Var, w73Var, m10Var, qibVar);
        this.y2 = bjbVar;
    }

    @Override
    public final void A0(boolean z) {
        bjb bjbVar = this.y2;
        qib qibVar = bjbVar.Y0;
        if (qibVar != null) {
            qibVar.x(6, z);
            z81 z81Var = bjbVar.k1;
            if (z81Var != null) {
                ((zl8) z81Var.c).a(bjbVar.Y0.j(), true);
            }
        }
        rib ribVar = bjbVar.d1;
        if (ribVar != null) {
            ribVar.e0 = z;
            ribVar.M.b(z);
        }
    }

    @Override
    public final void B(boolean z) {
        bjb bjbVar = this.y2;
        bjbVar.p1.a(true, z, bjbVar.j0);
    }

    @Override
    public final void C() {
        bjb bjbVar = this.y2;
        bjbVar.w1.P0(false);
        bjbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = bjbVar.d1.animate().alpha(0.0f).setDuration(180L);
        j63 j63Var = j63.g;
        duration.setInterpolator(j63Var).start();
        if (bjbVar.h0 != 2) {
            bjbVar.Z0.clearAnimation();
            bjbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(j63Var).start();
        }
        W0(o(), false);
    }

    public final void W0(boolean z, boolean z2) {
        long j;
        bjb bjbVar = this.y2;
        xcc xccVar = bjbVar.q1;
        if (z) {
            xccVar.setVisibility(0);
            bjbVar.q1.setAlpha(0.0f);
            bjbVar.q1.clearAnimation();
            bjbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.g).start();
            return;
        }
        xccVar.a(false, z2);
        bjbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = bjbVar.q1.animate().alpha(0.0f).withEndAction(new i28(this, (byte) 1)).setDuration(180L).setInterpolator(j63.g);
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
        bjb bjbVar = this.y2;
        bjbVar.p1.b(bjbVar.d1.getText());
        zs8 zs8Var = bjbVar.p1;
        if (z && this.x2) {
            z2 = true;
        } else {
            z2 = false;
        }
        zs8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        j64 j64Var;
        if (!o()) {
            z = false;
        }
        bjb bjbVar = this.y2;
        bjbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = bjbVar.d1.animate();
        float f2 = 0.0f;
        if (bjbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        j63 j63Var = j63.g;
        duration.setInterpolator(j63Var).start();
        bjbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = bjbVar.Z0.animate();
        int i = bjbVar.h0;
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
        bjb bjbVar = this.y2;
        bjbVar.d1.f.l();
        bjbVar.l0(0, false, true);
        j64 j64Var = this.D0;
        if ((j64Var instanceof dtb) && !this.E0) {
            dtb dtbVar = (dtb) j64Var;
            if (dtbVar instanceof ld1) {
                ld1 ld1Var = (ld1) dtbVar;
                ld1Var.z();
                if (ld1Var.E0 == null) {
                    return;
                }
            }
            this.E0 = true;
            dtbVar.q();
            View focusedView = dtbVar.getFocusedView();
            focusedView.requestFocus();
            pl.G3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.y2.w1.P0(false);
    }
}
