package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class uf1 implements ViewTreeObserver.OnPreDrawListener {
    public final View a;
    public final na9 b;
    public final vf1 c;

    public uf1(vf1 vf1Var, View view, na9 na9Var) {
        this.c = vf1Var;
        this.a = view;
        this.b = na9Var;
    }

    @Override
    public final boolean onPreDraw() {
        int i;
        View view = this.a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        yf1 yf1Var = this.c.n;
        int measuredHeight = yf1Var.w.getMeasuredHeight();
        int top = view.getTop();
        view.getBottom();
        if (top >= 0) {
            i = 0;
        } else {
            i = -top;
        }
        int i2 = i;
        int measuredHeight2 = view.getMeasuredHeight();
        if (measuredHeight2 > measuredHeight) {
            measuredHeight2 = i2 + measuredHeight;
        }
        View view2 = this.b.a;
        if (view2 instanceof ec2) {
            ((ec2) view).D3(i2, measuredHeight2 - i2, (yf1Var.Y.getHeightWithKeyboard() - gl.M(48.0f)) - yf1Var.w.getTop(), 0.0f, (view.getY() + yf1.u0(yf1Var).getMeasuredHeight()) - yf1Var.Y.getBackgroundTranslationY(), yf1Var.Y.getMeasuredWidth(), yf1Var.Y.getBackgroundSizeY(), 0, 0, 0);
            return true;
        } else if ((view2 instanceof fl1) && yf1.w0(yf1Var) != null && yf1Var.Y != null) {
            ((fl1) view).j0((view.getY() + yf1.x0(yf1Var).getMeasuredHeight()) - yf1Var.Y.getBackgroundTranslationY(), yf1Var.Y.getBackgroundSizeY());
            return true;
        } else {
            return true;
        }
    }
}
