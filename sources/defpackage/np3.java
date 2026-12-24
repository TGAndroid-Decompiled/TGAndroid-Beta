package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class np3 extends sfa {
    public final id5 d1;
    public final id5 e1;
    public final gq3 f1;

    public np3(gq3 gq3Var, Activity activity, gq3 gq3Var2, int i, int i2, int i3, long j, ew6 ew6Var) {
        super(activity, gq3Var2, i, i2, i3, j, ew6Var);
        this.f1 = gq3Var;
        this.d1 = new id5(2);
        this.e1 = new id5(8);
    }

    public final void T() {
        ka5 ka5Var;
        ka5Var = ((e) this.f1).glassEngine;
        ka5Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        gq3 gq3Var = this.f1;
        if (gq3Var.e0 != null || gq3Var.d3 != 0) {
            int M = cn.M(54.0f);
            aVar = ((e) gq3Var).actionBar;
            int M2 = (cn.M(gq3Var.a) + aVar.getMeasuredHeight()) - cn.M(2.0f);
            if (gq3Var.d3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            jq3 jq3Var = gq3Var.O1;
            if (jq3Var != null) {
                i2 = (int) jq3Var.c(cn.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int q1 = l8c.q1(0.7f, gq3Var.getThemedColor(l8c.X5));
            id5 id5Var = this.d1;
            id5Var.b(q1);
            id5Var.c(i4, 0);
            id5Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            id5Var.draw(canvas);
        }
        if (gq3Var.p4 > cn.M(32.0f)) {
            int q12 = l8c.q1(0.9f, gq3Var.getThemedColor(l8c.X5));
            id5 id5Var2 = this.e1;
            id5Var2.b(q12);
            id5Var2.setBounds(0, getMeasuredHeight() - gq3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            id5Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        ka5 ka5Var;
        super.setAlpha(f);
        ka5Var = ((e) this.f1).glassEngine;
        ka5Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kea keaVar = this.f1.d0;
        if (keaVar != null) {
            keaVar.setTranslationY(f);
        }
    }

    @Override
    public final void y(int i) {
        boolean z;
        aq0 aq0Var = this.c0;
        if (aq0Var != null && aq0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.f1.I5(z);
    }
}
