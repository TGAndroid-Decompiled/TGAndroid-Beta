package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hm3 extends p5a {
    public final z85 d1;
    public final z85 e1;
    public final zm3 f1;

    public hm3(zm3 zm3Var, Activity activity, zm3 zm3Var2, int i, int i2, int i3, long j, gm3 gm3Var) {
        super(activity, zm3Var2, i, i2, i3, j, gm3Var);
        this.f1 = zm3Var;
        this.d1 = new z85(2);
        this.e1 = new z85(8);
    }

    public final void T() {
        c65 c65Var;
        c65Var = ((e) this.f1).glassEngine;
        c65Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        zm3 zm3Var = this.f1;
        if (zm3Var.e0 != null || zm3Var.d3 != 0) {
            int M = nm.M(54.0f);
            aVar = ((e) zm3Var).actionBar;
            int M2 = (nm.M(zm3Var.a) + aVar.getMeasuredHeight()) - nm.M(2.0f);
            if (zm3Var.d3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            cn3 cn3Var = zm3Var.O1;
            if (cn3Var != null) {
                i2 = (int) cn3Var.c(nm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int q1 = aje.q1(0.7f, zm3Var.getThemedColor(aje.X5));
            z85 z85Var = this.d1;
            z85Var.b(q1);
            z85Var.c(i4, 0);
            z85Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            z85Var.draw(canvas);
        }
        if (zm3Var.p4 > nm.M(32.0f)) {
            int q12 = aje.q1(0.9f, zm3Var.getThemedColor(aje.X5));
            z85 z85Var2 = this.e1;
            z85Var2.b(q12);
            z85Var2.setBounds(0, getMeasuredHeight() - zm3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            z85Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        c65 c65Var;
        super.setAlpha(f);
        c65Var = ((e) this.f1).glassEngine;
        c65Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        i4a i4aVar = this.f1.d0;
        if (i4aVar != null) {
            i4aVar.setTranslationY(f);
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
