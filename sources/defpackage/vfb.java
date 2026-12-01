package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class vfb extends i18 {
    public boolean t2;
    public final rgb u2;

    public vfb(rgb rgbVar, Context context, boolean z, File file, boolean z2, boolean z3, qgb qgbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zcb zcbVar, int i3, int i4, jr6 jr6Var, em0 em0Var, d73 d73Var, y00 y00Var, ggb ggbVar) {
        super(context, z, file, z2, z3, qgbVar, activity, i, bitmap, bitmap2, i2, arrayList, zcbVar, i3, i4, jr6Var, em0Var, d73Var, y00Var, ggbVar);
        this.u2 = rgbVar;
    }

    @Override
    public final void B(boolean z) {
        rgb rgbVar = this.u2;
        rgbVar.p1.a(true, z, rgbVar.j0);
    }

    @Override
    public final void C() {
        rgb rgbVar = this.u2;
        rgbVar.w1.N0(false);
        rgbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = rgbVar.d1.animate().alpha(0.0f).setDuration(180L);
        q53 q53Var = q53.g;
        duration.setInterpolator(q53Var).start();
        if (rgbVar.h0 != 2) {
            rgbVar.Z0.clearAnimation();
            rgbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(q53Var).start();
        }
        U0(o(), false);
    }

    public final void U0(boolean z, boolean z2) {
        long j;
        rgb rgbVar = this.u2;
        jac jacVar = rgbVar.q1;
        if (z) {
            jacVar.setVisibility(0);
            rgbVar.q1.setAlpha(0.0f);
            rgbVar.q1.clearAnimation();
            rgbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.g).start();
            return;
        }
        jacVar.a(false, z2);
        rgbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = rgbVar.q1.animate().alpha(0.0f).withEndAction(new h08(this, (byte) 1)).setDuration(180L).setInterpolator(q53.g);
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
        rgb rgbVar = this.u2;
        rgbVar.p1.b(rgbVar.d1.getText());
        xq8 xq8Var = rgbVar.p1;
        if (z && this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        xq8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        o54 o54Var;
        if (!o()) {
            z = false;
        }
        rgb rgbVar = this.u2;
        rgbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = rgbVar.d1.animate();
        float f2 = 0.0f;
        if (rgbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        q53 q53Var = q53.g;
        duration.setInterpolator(q53Var).start();
        rgbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = rgbVar.Z0.animate();
        int i = rgbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(q53Var).start();
        U0(false, z);
        if (z && (o54Var = this.z0) != null) {
            B0(o54Var);
        }
        S0();
        this.f2 = true;
        this.t2 = false;
    }

    @Override
    public final void f() {
        this.t2 = false;
        U0(o(), false);
        this.u2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.t2 = true;
        this.u2.w1.N0(false);
        U0(false, false);
    }

    @Override
    public final void j(boolean z) {
        this.u2.q1.a(z, false);
    }

    @Override
    public final void o0() {
        rgb rgbVar = this.u2;
        rgbVar.d1.f.l();
        rgbVar.l0(0, false, true);
        o54 o54Var = this.z0;
        if ((o54Var instanceof sqb) && !this.A0) {
            sqb sqbVar = (sqb) o54Var;
            if (sqbVar instanceof yc1) {
                yc1 yc1Var = (yc1) sqbVar;
                yc1Var.z();
                if (yc1Var.E0 == null) {
                    return;
                }
            }
            this.A0 = true;
            sqbVar.q();
            View focusedView = sqbVar.getFocusedView();
            focusedView.requestFocus();
            gl.F3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.u2.w1.N0(false);
    }

    @Override
    public final void y0(boolean z) {
        rgb rgbVar = this.u2;
        ggb ggbVar = rgbVar.Y0;
        if (ggbVar != null) {
            ggbVar.x(6, z);
            m81 m81Var = rgbVar.k1;
            if (m81Var != null) {
                ((yj8) m81Var.c).a(rgbVar.Y0.j(), true);
            }
        }
        hgb hgbVar = rgbVar.d1;
        if (hgbVar != null) {
            hgbVar.e0 = z;
            hgbVar.M.b(z);
        }
    }
}
