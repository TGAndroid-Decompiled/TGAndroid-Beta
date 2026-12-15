package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ul3 extends g6a {
    public final g75 a1;
    public final g75 b1;
    public final nm3 c1;

    public ul3(nm3 nm3Var, Activity activity, nm3 nm3Var2, int i, int i2, int i3, long j, ui9 ui9Var) {
        super(activity, nm3Var2, i, i2, i3, j, ui9Var);
        this.c1 = nm3Var;
        this.a1 = new g75(2);
        this.b1 = new g75(8);
    }

    public final void T() {
        j45 j45Var;
        j45Var = ((e) this.c1).glassEngine;
        j45Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        nm3 nm3Var = this.c1;
        if (nm3Var.b0 != null || nm3Var.a3 != 0) {
            int M = bm.M(54.0f);
            aVar = ((e) nm3Var).actionBar;
            int M2 = (bm.M(nm3Var.a) + aVar.getMeasuredHeight()) - bm.M(2.0f);
            if (nm3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            qm3 qm3Var = nm3Var.L1;
            if (qm3Var != null) {
                i2 = (int) qm3Var.c(bm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = vxb.p1(0.7f, nm3Var.getThemedColor(vxb.X5));
            g75 g75Var = this.a1;
            g75Var.b(p1);
            g75Var.c(i4, 0);
            g75Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            g75Var.draw(canvas);
        }
        if (nm3Var.m4 > bm.M(32.0f)) {
            int p12 = vxb.p1(0.9f, nm3Var.getThemedColor(vxb.X5));
            g75 g75Var2 = this.b1;
            g75Var2.b(p12);
            g75Var2.setBounds(0, getMeasuredHeight() - nm3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            g75Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        j45 j45Var;
        super.setAlpha(f);
        j45Var = ((e) this.c1).glassEngine;
        j45Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        y4a y4aVar = this.c1.a0;
        if (y4aVar != null) {
            y4aVar.setTranslationY(f);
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
