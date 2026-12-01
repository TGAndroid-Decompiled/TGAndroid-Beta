package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fk3 extends i2a {
    public final d45 b1;
    public final d45 c1;
    public final yk3 d1;

    public fk3(yk3 yk3Var, Activity activity, yk3 yk3Var2, int i, int i2, int i3, long j, m25 m25Var) {
        super(activity, yk3Var2, i, i2, i3, j, m25Var);
        this.d1 = yk3Var;
        this.b1 = new d45(2);
        this.c1 = new d45(8);
    }

    public final void T() {
        k15 k15Var;
        k15Var = ((e) this.d1).glassEngine;
        k15Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        yk3 yk3Var = this.d1;
        if (yk3Var.b0 != null || yk3Var.a3 != 0) {
            int M = gl.M(54.0f);
            aVar = ((e) yk3Var).actionBar;
            int M2 = (gl.M(yk3Var.a) + aVar.getMeasuredHeight()) - gl.M(2.0f);
            if (yk3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            bl3 bl3Var = yk3Var.L1;
            if (bl3Var != null) {
                i2 = (int) bl3Var.c(gl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = ctb.p1(0.7f, yk3Var.getThemedColor(ctb.d6));
            d45 d45Var = this.b1;
            d45Var.b(p1);
            d45Var.c(i4, 0);
            d45Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            d45Var.draw(canvas);
        }
        if (yk3Var.m4 > gl.M(32.0f)) {
            int p12 = ctb.p1(0.9f, yk3Var.getThemedColor(ctb.d6));
            d45 d45Var2 = this.c1;
            d45Var2.b(p12);
            d45Var2.setBounds(0, getMeasuredHeight() - yk3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            d45Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        k15 k15Var;
        super.setAlpha(f);
        k15Var = ((e) this.d1).glassEngine;
        k15Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        y0a y0aVar = this.d1.a0;
        if (y0aVar != null) {
            y0aVar.setTranslationY(f);
        }
    }

    @Override
    public final void y(int i) {
        boolean z;
        mn0 mn0Var = this.W;
        if (mn0Var != null && mn0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.d1.z5(z);
    }
}
