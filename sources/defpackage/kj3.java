package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kj3 extends zz9 {
    public final k25 b1;
    public final k25 c1;
    public final dk3 d1;

    public kj3(dk3 dk3Var, Activity activity, dk3 dk3Var2, int i, int i2, int i3, long j, jj3 jj3Var) {
        super(activity, dk3Var2, i, i2, i3, j, jj3Var);
        this.d1 = dk3Var;
        this.b1 = new k25(2);
        this.c1 = new k25(8);
    }

    public final void U() {
        sz4 sz4Var;
        sz4Var = ((e) this.d1).glassEngine;
        sz4Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        dk3 dk3Var = this.d1;
        if (dk3Var.b0 != null || dk3Var.a3 != 0) {
            int M = gl.M(54.0f);
            aVar = ((e) dk3Var).actionBar;
            int M2 = (gl.M(dk3Var.a) + aVar.getMeasuredHeight()) - gl.M(2.0f);
            if (dk3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            gk3 gk3Var = dk3Var.L1;
            if (gk3Var != null) {
                i2 = (int) gk3Var.c(gl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = pqb.p1(0.7f, dk3Var.getThemedColor(pqb.d6));
            k25 k25Var = this.b1;
            k25Var.b(p1);
            k25Var.c(i4, 0);
            k25Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            k25Var.draw(canvas);
        }
        if (dk3Var.m4 > gl.M(32.0f)) {
            int p12 = pqb.p1(0.9f, dk3Var.getThemedColor(pqb.d6));
            k25 k25Var2 = this.c1;
            k25Var2.b(p12);
            k25Var2.setBounds(0, getMeasuredHeight() - dk3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            k25Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        sz4 sz4Var;
        super.setAlpha(f);
        sz4Var = ((e) this.d1).glassEngine;
        sz4Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        oy9 oy9Var = this.d1.a0;
        if (oy9Var != null) {
            oy9Var.setTranslationY(f);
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
