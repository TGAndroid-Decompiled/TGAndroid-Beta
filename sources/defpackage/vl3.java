package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vl3 extends j6a {
    public final i75 a1;
    public final i75 b1;
    public final om3 c1;

    public vl3(om3 om3Var, Activity activity, om3 om3Var2, int i, int i2, int i3, long j, xi9 xi9Var) {
        super(activity, om3Var2, i, i2, i3, j, xi9Var);
        this.c1 = om3Var;
        this.a1 = new i75(2);
        this.b1 = new i75(8);
    }

    public final void T() {
        l45 l45Var;
        l45Var = ((e) this.c1).glassEngine;
        l45Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        om3 om3Var = this.c1;
        if (om3Var.b0 != null || om3Var.a3 != 0) {
            int M = bm.M(54.0f);
            aVar = ((e) om3Var).actionBar;
            int M2 = (bm.M(om3Var.a) + aVar.getMeasuredHeight()) - bm.M(2.0f);
            if (om3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            rm3 rm3Var = om3Var.L1;
            if (rm3Var != null) {
                i2 = (int) rm3Var.c(bm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = cyb.p1(0.7f, om3Var.getThemedColor(cyb.X5));
            i75 i75Var = this.a1;
            i75Var.b(p1);
            i75Var.c(i4, 0);
            i75Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            i75Var.draw(canvas);
        }
        if (om3Var.m4 > bm.M(32.0f)) {
            int p12 = cyb.p1(0.9f, om3Var.getThemedColor(cyb.X5));
            i75 i75Var2 = this.b1;
            i75Var2.b(p12);
            i75Var2.setBounds(0, getMeasuredHeight() - om3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            i75Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        l45 l45Var;
        super.setAlpha(f);
        l45Var = ((e) this.c1).glassEngine;
        l45Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        b5a b5aVar = this.c1.a0;
        if (b5aVar != null) {
            b5aVar.setTranslationY(f);
        }
    }

    @Override
    public final void y(int i) {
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
