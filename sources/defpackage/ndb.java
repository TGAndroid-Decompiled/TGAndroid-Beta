package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class ndb extends az7 {
    public boolean n2;
    public final jeb o2;

    public ndb(jeb jebVar, Context context, boolean z, File file, boolean z2, boolean z3, ieb iebVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, rab rabVar, int i3, int i4, jp6 jp6Var, tl0 tl0Var, g63 g63Var, n00 n00Var, ydb ydbVar) {
        super(context, z, file, z2, z3, iebVar, activity, i, bitmap, bitmap2, i2, arrayList, rabVar, i3, i4, jp6Var, tl0Var, g63Var, n00Var, ydbVar);
        this.o2 = jebVar;
    }

    @Override
    public final void B(boolean z) {
        jeb jebVar = this.o2;
        jebVar.p1.a(true, z, jebVar.j0);
    }

    @Override
    public final void C() {
        jeb jebVar = this.o2;
        jebVar.w1.N0(false);
        jebVar.d1.clearAnimation();
        ViewPropertyAnimator duration = jebVar.d1.animate().alpha(0.0f).setDuration(180L);
        t43 t43Var = t43.g;
        duration.setInterpolator(t43Var).start();
        if (jebVar.h0 != 2) {
            jebVar.Z0.clearAnimation();
            jebVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(t43Var).start();
        }
        U0(o(), false);
    }

    public final void U0(boolean z, boolean z2) {
        long j;
        jeb jebVar = this.o2;
        a8c a8cVar = jebVar.q1;
        if (z) {
            a8cVar.setVisibility(0);
            jebVar.q1.setAlpha(0.0f);
            jebVar.q1.clearAnimation();
            jebVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(t43.g).start();
            return;
        }
        a8cVar.a(false, z2);
        jebVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = jebVar.q1.animate().alpha(0.0f).withEndAction(new zx7(this, (byte) 1)).setDuration(180L).setInterpolator(t43.g);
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
        jeb jebVar = this.o2;
        jebVar.p1.b(jebVar.d1.getText());
        oo8 oo8Var = jebVar.p1;
        if (z && this.n2) {
            z2 = true;
        } else {
            z2 = false;
        }
        oo8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        q44 q44Var;
        if (!o()) {
            z = false;
        }
        jeb jebVar = this.o2;
        jebVar.d1.clearAnimation();
        ViewPropertyAnimator animate = jebVar.d1.animate();
        float f2 = 0.0f;
        if (jebVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        t43 t43Var = t43.g;
        duration.setInterpolator(t43Var).start();
        jebVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = jebVar.Z0.animate();
        int i = jebVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(t43Var).start();
        U0(false, z);
        if (z && (q44Var = this.t0) != null) {
            B0(q44Var);
        }
        S0();
        this.Z1 = true;
        this.n2 = false;
    }

    @Override
    public final void f() {
        this.n2 = false;
        U0(o(), false);
        this.o2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.n2 = true;
        this.o2.w1.N0(false);
        U0(false, false);
    }

    @Override
    public final void j(boolean z) {
        this.o2.q1.a(z, false);
    }

    @Override
    public final void o0() {
        jeb jebVar = this.o2;
        jebVar.d1.f.d();
        jebVar.l0(0, false, true);
        q44 q44Var = this.t0;
        if ((q44Var instanceof hob) && !this.u0) {
            hob hobVar = (hob) q44Var;
            if (hobVar instanceof mc1) {
                mc1 mc1Var = (mc1) hobVar;
                mc1Var.z();
                if (mc1Var.E0 == null) {
                    return;
                }
            }
            this.u0 = true;
            hobVar.q();
            View focusedView = hobVar.getFocusedView();
            focusedView.requestFocus();
            gl.F3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.o2.w1.N0(false);
    }

    @Override
    public final void y0(boolean z) {
        jeb jebVar = this.o2;
        ydb ydbVar = jebVar.Y0;
        if (ydbVar != null) {
            ydbVar.x(6, z);
            b81 b81Var = jebVar.k1;
            if (b81Var != null) {
                ((oh8) b81Var.c).a(jebVar.Y0.j(), true);
            }
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null) {
            zdbVar.e0 = z;
            zdbVar.M.b(z);
        }
    }
}
