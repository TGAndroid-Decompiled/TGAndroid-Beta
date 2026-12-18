package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class io3 extends dea {
    public final zb5 d1;
    public final zb5 e1;
    public final bp3 f1;

    public io3(bp3 bp3Var, Activity activity, bp3 bp3Var2, int i, int i2, int i3, long j, uu6 uu6Var) {
        super(activity, bp3Var2, i, i2, i3, j, uu6Var);
        this.f1 = bp3Var;
        this.d1 = new zb5(2);
        this.e1 = new zb5(8);
    }

    public final void T() {
        b95 b95Var;
        b95Var = ((e) this.f1).glassEngine;
        b95Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        bp3 bp3Var = this.f1;
        if (bp3Var.e0 != null || bp3Var.d3 != 0) {
            int M = cm.M(54.0f);
            aVar = ((e) bp3Var).actionBar;
            int M2 = (cm.M(bp3Var.a) + aVar.getMeasuredHeight()) - cm.M(2.0f);
            if (bp3Var.d3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            ep3 ep3Var = bp3Var.O1;
            if (ep3Var != null) {
                i2 = (int) ep3Var.c(cm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = j6c.p1(0.7f, bp3Var.getThemedColor(j6c.X5));
            zb5 zb5Var = this.d1;
            zb5Var.b(p1);
            zb5Var.c(i4, 0);
            zb5Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            zb5Var.draw(canvas);
        }
        if (bp3Var.p4 > cm.M(32.0f)) {
            int p12 = j6c.p1(0.9f, bp3Var.getThemedColor(j6c.X5));
            zb5 zb5Var2 = this.e1;
            zb5Var2.b(p12);
            zb5Var2.setBounds(0, getMeasuredHeight() - bp3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            zb5Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        b95 b95Var;
        super.setAlpha(f);
        b95Var = ((e) this.f1).glassEngine;
        b95Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        vca vcaVar = this.f1.d0;
        if (vcaVar != null) {
            vcaVar.setTranslationY(f);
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
        this.f1.J5(z);
    }
}
