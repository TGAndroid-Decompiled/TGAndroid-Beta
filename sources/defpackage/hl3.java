package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hl3 extends c5a {
    public final q65 a1;
    public final q65 b1;
    public final am3 c1;

    public hl3(am3 am3Var, Activity activity, am3 am3Var2, int i, int i2, int i3, long j, a55 a55Var) {
        super(activity, am3Var2, i, i2, i3, j, a55Var);
        this.c1 = am3Var;
        this.a1 = new q65(2);
        this.b1 = new q65(8);
    }

    public final void S() {
        y35 y35Var;
        y35Var = ((e) this.c1).glassEngine;
        y35Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        am3 am3Var = this.c1;
        if (am3Var.b0 != null || am3Var.a3 != 0) {
            int M = am.M(54.0f);
            aVar = ((e) am3Var).actionBar;
            int M2 = (am.M(am3Var.a) + aVar.getMeasuredHeight()) - am.M(2.0f);
            if (am3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            dm3 dm3Var = am3Var.L1;
            if (dm3Var != null) {
                i2 = (int) dm3Var.c(am.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int r1 = jwb.r1(0.7f, am3Var.getThemedColor(jwb.d6));
            q65 q65Var = this.a1;
            q65Var.b(r1);
            q65Var.c(i4, 0);
            q65Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            q65Var.draw(canvas);
        }
        if (am3Var.m4 > am.M(32.0f)) {
            int r12 = jwb.r1(0.9f, am3Var.getThemedColor(jwb.d6));
            q65 q65Var2 = this.b1;
            q65Var2.b(r12);
            q65Var2.setBounds(0, getMeasuredHeight() - am3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            q65Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        y35 y35Var;
        super.setAlpha(f);
        y35Var = ((e) this.c1).glassEngine;
        y35Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        t3a t3aVar = this.c1.a0;
        if (t3aVar != null) {
            t3aVar.setTranslationY(f);
        }
    }

    @Override
    public final void w(int i) {
        boolean z;
        ko0 ko0Var = this.W;
        if (ko0Var != null && ko0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.c1.B5(z);
    }
}
