package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mj3 extends g1a {
    public final f35 b1;
    public final f35 c1;
    public final gk3 d1;

    public mj3(gk3 gk3Var, Activity activity, gk3 gk3Var2, int i, int i2, int i3, long j, pdd pddVar) {
        super(activity, gk3Var2, i, i2, i3, j, pddVar);
        this.d1 = gk3Var;
        this.b1 = new f35(2);
        this.c1 = new f35(8);
    }

    public final void U() {
        n05 n05Var;
        n05Var = ((e) this.d1).glassEngine;
        n05Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        gk3 gk3Var = this.d1;
        if (gk3Var.b0 != null || gk3Var.a3 != 0) {
            int M = hl.M(54.0f);
            aVar = ((e) gk3Var).actionBar;
            int M2 = (hl.M(gk3Var.a) + aVar.getMeasuredHeight()) - hl.M(2.0f);
            if (gk3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            jk3 jk3Var = gk3Var.L1;
            if (jk3Var != null) {
                i2 = (int) jk3Var.c(hl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = xrb.p1(0.7f, gk3Var.getThemedColor(xrb.d6));
            f35 f35Var = this.b1;
            f35Var.b(p1);
            f35Var.c(i4, 0);
            f35Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            f35Var.draw(canvas);
        }
        if (gk3Var.m4 > hl.M(32.0f)) {
            int p12 = xrb.p1(0.9f, gk3Var.getThemedColor(xrb.d6));
            f35 f35Var2 = this.c1;
            f35Var2.b(p12);
            f35Var2.setBounds(0, getMeasuredHeight() - gk3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            f35Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        n05 n05Var;
        super.setAlpha(f);
        n05Var = ((e) this.d1).glassEngine;
        n05Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        vz9 vz9Var = this.d1.a0;
        if (vz9Var != null) {
            vz9Var.setTranslationY(f);
        }
    }

    @Override
    public final void z(int i) {
        boolean z;
        bn0 bn0Var = this.W;
        if (bn0Var != null && bn0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.d1.z5(z);
    }
}
