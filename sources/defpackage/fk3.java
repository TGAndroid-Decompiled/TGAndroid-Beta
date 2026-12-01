package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fk3 extends f2a {
    public final c45 b1;
    public final c45 c1;
    public final yk3 d1;

    public fk3(yk3 yk3Var, Activity activity, yk3 yk3Var2, int i, int i2, int i3, long j, l25 l25Var) {
        super(activity, yk3Var2, i, i2, i3, j, l25Var);
        this.d1 = yk3Var;
        this.b1 = new c45(2);
        this.c1 = new c45(8);
    }

    public final void T() {
        j15 j15Var;
        j15Var = ((e) this.d1).glassEngine;
        j15Var.g++;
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
            int p1 = zsb.p1(0.7f, yk3Var.getThemedColor(zsb.d6));
            c45 c45Var = this.b1;
            c45Var.b(p1);
            c45Var.c(i4, 0);
            c45Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            c45Var.draw(canvas);
        }
        if (yk3Var.m4 > gl.M(32.0f)) {
            int p12 = zsb.p1(0.9f, yk3Var.getThemedColor(zsb.d6));
            c45 c45Var2 = this.c1;
            c45Var2.b(p12);
            c45Var2.setBounds(0, getMeasuredHeight() - yk3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            c45Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        j15 j15Var;
        super.setAlpha(f);
        j15Var = ((e) this.d1).glassEngine;
        j15Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        v0a v0aVar = this.d1.a0;
        if (v0aVar != null) {
            v0aVar.setTranslationY(f);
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
