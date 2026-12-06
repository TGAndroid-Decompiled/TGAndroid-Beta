package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class oib extends q38 {
    public boolean d2;
    public final kjb e2;

    public oib(kjb kjbVar, Context context, boolean z, File file, boolean z2, boolean z3, jjb jjbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ufb ufbVar, int i3, int i4, us6 us6Var, wm0 wm0Var, b83 b83Var, r10 r10Var, zib zibVar) {
        super(context, z, file, z2, z3, jjbVar, activity, i, bitmap, bitmap2, i2, arrayList, ufbVar, i3, i4, us6Var, wm0Var, b83Var, r10Var, zibVar);
        this.e2 = kjbVar;
    }

    @Override
    public final void B(boolean z) {
        kjb kjbVar = this.e2;
        kjbVar.p1.a(true, z, kjbVar.j0);
    }

    @Override
    public final void C() {
        kjb kjbVar = this.e2;
        kjbVar.w1.I0(false);
        kjbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = kjbVar.d1.animate().alpha(0.0f).setDuration(180L);
        n63 n63Var = n63.g;
        duration.setInterpolator(n63Var).start();
        if (kjbVar.h0 != 2) {
            kjbVar.Z0.clearAnimation();
            kjbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(n63Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        kjb kjbVar = this.e2;
        cdc cdcVar = kjbVar.q1;
        if (z) {
            cdcVar.setVisibility(0);
            kjbVar.q1.setAlpha(0.0f);
            kjbVar.q1.clearAnimation();
            kjbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(n63.g).start();
            return;
        }
        cdcVar.a(false, z2);
        kjbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = kjbVar.q1.animate().alpha(0.0f).withEndAction(new p28(this, (byte) 1)).setDuration(180L).setInterpolator(n63.g);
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
        kjb kjbVar = this.e2;
        kjbVar.p1.b(kjbVar.d1.getText());
        gt8 gt8Var = kjbVar.p1;
        if (z && this.d2) {
            z2 = true;
        } else {
            z2 = false;
        }
        gt8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        n64 n64Var;
        if (!o()) {
            z = false;
        }
        kjb kjbVar = this.e2;
        kjbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = kjbVar.d1.animate();
        float f2 = 0.0f;
        if (kjbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        n63 n63Var = n63.g;
        duration.setInterpolator(n63Var).start();
        kjbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = kjbVar.Z0.animate();
        int i = kjbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(n63Var).start();
        P0(false, z);
        if (z && (n64Var = this.j0) != null) {
            v0(n64Var);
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
        kjb kjbVar = this.e2;
        kjbVar.d1.f.l();
        kjbVar.l0(0, false, true);
        n64 n64Var = this.j0;
        if ((n64Var instanceof ktb) && !this.k0) {
            ktb ktbVar = (ktb) n64Var;
            if (ktbVar instanceof qd1) {
                qd1 qd1Var = (qd1) ktbVar;
                qd1Var.z();
                if (qd1Var.E0 == null) {
                    return;
                }
            }
            this.k0 = true;
            ktbVar.q();
            View focusedView = ktbVar.getFocusedView();
            focusedView.requestFocus();
            ul.G3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.e2.q1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        kjb kjbVar = this.e2;
        zib zibVar = kjbVar.Y0;
        if (zibVar != null) {
            zibVar.x(6, z);
            e91 e91Var = kjbVar.k1;
            if (e91Var != null) {
                ((gm8) e91Var.c).a(kjbVar.Y0.j(), true);
            }
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            ajbVar.e0 = z;
            ajbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.e2.w1.I0(false);
    }
}
