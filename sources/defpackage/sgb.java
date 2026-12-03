package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class sgb extends c28 {
    public boolean x2;
    public final ohb y2;

    public sgb(ohb ohbVar, Context context, boolean z, File file, boolean z2, boolean z3, nhb nhbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, wdb wdbVar, int i3, int i4, es6 es6Var, rm0 rm0Var, x73 x73Var, m10 m10Var, dhb dhbVar) {
        super(context, z, file, z2, z3, nhbVar, activity, i, bitmap, bitmap2, i2, arrayList, wdbVar, i3, i4, es6Var, rm0Var, x73Var, m10Var, dhbVar);
        this.y2 = ohbVar;
    }

    @Override
    public final void A0(boolean z) {
        ohb ohbVar = this.y2;
        dhb dhbVar = ohbVar.Y0;
        if (dhbVar != null) {
            dhbVar.x(6, z);
            z81 z81Var = ohbVar.k1;
            if (z81Var != null) {
                ((sk8) z81Var.c).a(ohbVar.Y0.j(), true);
            }
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null) {
            ehbVar.e0 = z;
            ehbVar.M.b(z);
        }
    }

    @Override
    public final void B(boolean z) {
        ohb ohbVar = this.y2;
        ohbVar.p1.a(true, z, ohbVar.j0);
    }

    @Override
    public final void C() {
        ohb ohbVar = this.y2;
        ohbVar.w1.P0(false);
        ohbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = ohbVar.d1.animate().alpha(0.0f).setDuration(180L);
        k63 k63Var = k63.g;
        duration.setInterpolator(k63Var).start();
        if (ohbVar.h0 != 2) {
            ohbVar.Z0.clearAnimation();
            ohbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(k63Var).start();
        }
        W0(o(), false);
    }

    public final void W0(boolean z, boolean z2) {
        long j;
        ohb ohbVar = this.y2;
        ibc ibcVar = ohbVar.q1;
        if (z) {
            ibcVar.setVisibility(0);
            ohbVar.q1.setAlpha(0.0f);
            ohbVar.q1.clearAnimation();
            ohbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(k63.g).start();
            return;
        }
        ibcVar.a(false, z2);
        ohbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = ohbVar.q1.animate().alpha(0.0f).withEndAction(new b18(this, (byte) 1)).setDuration(180L).setInterpolator(k63.g);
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
        ohb ohbVar = this.y2;
        ohbVar.p1.b(ohbVar.d1.getText());
        qr8 qr8Var = ohbVar.p1;
        if (z && this.x2) {
            z2 = true;
        } else {
            z2 = false;
        }
        qr8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        k64 k64Var;
        if (!o()) {
            z = false;
        }
        ohb ohbVar = this.y2;
        ohbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = ohbVar.d1.animate();
        float f2 = 0.0f;
        if (ohbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        k63 k63Var = k63.g;
        duration.setInterpolator(k63Var).start();
        ohbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = ohbVar.Z0.animate();
        int i = ohbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(k63Var).start();
        W0(false, z);
        if (z && (k64Var = this.D0) != null) {
            D0(k64Var);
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
        ohb ohbVar = this.y2;
        ohbVar.d1.f.l();
        ohbVar.l0(0, false, true);
        k64 k64Var = this.D0;
        if ((k64Var instanceof qrb) && !this.E0) {
            qrb qrbVar = (qrb) k64Var;
            if (qrbVar instanceof ld1) {
                ld1 ld1Var = (ld1) qrbVar;
                ld1Var.z();
                if (ld1Var.E0 == null) {
                    return;
                }
            }
            this.E0 = true;
            qrbVar.q();
            View focusedView = qrbVar.getFocusedView();
            focusedView.requestFocus();
            pl.G3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.y2.w1.P0(false);
    }
}
