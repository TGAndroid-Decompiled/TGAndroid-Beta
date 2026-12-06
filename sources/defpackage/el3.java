package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class el3 extends q4a {
    public final m55 a1;
    public final m55 b1;
    public final xl3 c1;

    public el3(xl3 xl3Var, Activity activity, xl3 xl3Var2, int i, int i2, int i3, long j, bu9 bu9Var) {
        super(activity, xl3Var2, i, i2, i3, j, bu9Var);
        this.c1 = xl3Var;
        this.a1 = new m55(2);
        this.b1 = new m55(8);
    }

    public final void T() {
        t25 t25Var;
        t25Var = ((e) this.c1).glassEngine;
        t25Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        xl3 xl3Var = this.c1;
        if (xl3Var.b0 != null || xl3Var.a3 != 0) {
            int M = ul.M(54.0f);
            aVar = ((e) xl3Var).actionBar;
            int M2 = (ul.M(xl3Var.a) + aVar.getMeasuredHeight()) - ul.M(2.0f);
            if (xl3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            am3 am3Var = xl3Var.L1;
            if (am3Var != null) {
                i2 = (int) am3Var.c(ul.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int r1 = svb.r1(0.7f, xl3Var.getThemedColor(svb.d6));
            m55 m55Var = this.a1;
            m55Var.b(r1);
            m55Var.c(i4, 0);
            m55Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            m55Var.draw(canvas);
        }
        if (xl3Var.m4 > ul.M(32.0f)) {
            int r12 = svb.r1(0.9f, xl3Var.getThemedColor(svb.d6));
            m55 m55Var2 = this.b1;
            m55Var2.b(r12);
            m55Var2.setBounds(0, getMeasuredHeight() - xl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            m55Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        t25 t25Var;
        super.setAlpha(f);
        t25Var = ((e) this.c1).glassEngine;
        t25Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        g3a g3aVar = this.c1.a0;
        if (g3aVar != null) {
            g3aVar.setTranslationY(f);
        }
    }

    @Override
    public final void y(int i) {
        boolean z;
        eo0 eo0Var = this.W;
        if (eo0Var != null && eo0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.c1.A5(z);
    }
}
