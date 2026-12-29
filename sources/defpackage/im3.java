package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class im3 extends l7a {
    public final a95 d1;
    public final a95 e1;
    public final an3 f1;

    public im3(an3 an3Var, Activity activity, an3 an3Var2, int i, int i2, int i3, long j, hm3 hm3Var) {
        super(activity, an3Var2, i, i2, i3, j, hm3Var);
        this.f1 = an3Var;
        this.d1 = new a95(2);
        this.e1 = new a95(8);
    }

    public final void T() {
        d65 d65Var;
        d65Var = ((e) this.f1).glassEngine;
        d65Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        an3 an3Var = this.f1;
        if (an3Var.e0 != null || an3Var.d3 != 0) {
            int M = nm.M(54.0f);
            aVar = ((e) an3Var).actionBar;
            int M2 = (nm.M(an3Var.a) + aVar.getMeasuredHeight()) - nm.M(2.0f);
            if (an3Var.d3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            dn3 dn3Var = an3Var.O1;
            if (dn3Var != null) {
                i2 = (int) dn3Var.c(nm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int q1 = yle.q1(0.7f, an3Var.getThemedColor(yle.X5));
            a95 a95Var = this.d1;
            a95Var.b(q1);
            a95Var.c(i4, 0);
            a95Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            a95Var.draw(canvas);
        }
        if (an3Var.p4 > nm.M(32.0f)) {
            int q12 = yle.q1(0.9f, an3Var.getThemedColor(yle.X5));
            a95 a95Var2 = this.e1;
            a95Var2.b(q12);
            a95Var2.setBounds(0, getMeasuredHeight() - an3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            a95Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        d65 d65Var;
        super.setAlpha(f);
        d65Var = ((e) this.f1).glassEngine;
        d65Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        d6a d6aVar = this.f1.d0;
        if (d6aVar != null) {
            d6aVar.setTranslationY(f);
        }
    }

    @Override
    public final void y(int i) {
        boolean z;
        ap0 ap0Var = this.c0;
        if (ap0Var != null && ap0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.f1.I5(z);
    }
}
