package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gp3 extends kfa {
    public final cd5 d1;
    public final cd5 e1;
    public final zp3 f1;

    public gp3(zp3 zp3Var, Activity activity, zp3 zp3Var2, int i, int i2, int i3, long j, hk3 hk3Var) {
        super(activity, zp3Var2, i, i2, i3, j, hk3Var);
        this.f1 = zp3Var;
        this.d1 = new cd5(2);
        this.e1 = new cd5(8);
    }

    public final void T() {
        ea5 ea5Var;
        ea5Var = ((e) this.f1).glassEngine;
        ea5Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        zp3 zp3Var = this.f1;
        if (zp3Var.e0 != null || zp3Var.d3 != 0) {
            int M = an.M(54.0f);
            aVar = ((e) zp3Var).actionBar;
            int M2 = (an.M(zp3Var.a) + aVar.getMeasuredHeight()) - an.M(2.0f);
            if (zp3Var.d3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            cq3 cq3Var = zp3Var.O1;
            if (cq3Var != null) {
                i2 = (int) cq3Var.c(an.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int q1 = ord.q1(0.7f, zp3Var.getThemedColor(ord.X5));
            cd5 cd5Var = this.d1;
            cd5Var.b(q1);
            cd5Var.c(i4, 0);
            cd5Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            cd5Var.draw(canvas);
        }
        if (zp3Var.p4 > an.M(32.0f)) {
            int q12 = ord.q1(0.9f, zp3Var.getThemedColor(ord.X5));
            cd5 cd5Var2 = this.e1;
            cd5Var2.b(q12);
            cd5Var2.setBounds(0, getMeasuredHeight() - zp3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            cd5Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        ea5 ea5Var;
        super.setAlpha(f);
        ea5Var = ((e) this.f1).glassEngine;
        ea5Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cea ceaVar = this.f1.d0;
        if (ceaVar != null) {
            ceaVar.setTranslationY(f);
        }
    }

    @Override
    public final void x(int i) {
        boolean z;
        wp0 wp0Var = this.c0;
        if (wp0Var != null && wp0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.f1.I5(z);
    }
}
