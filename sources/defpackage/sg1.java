package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class sg1 implements ViewTreeObserver.OnPreDrawListener {
    public final View a;
    public final xa9 b;
    public final tg1 c;

    public sg1(tg1 tg1Var, View view, xa9 xa9Var) {
        this.c = tg1Var;
        this.a = view;
        this.b = xa9Var;
    }

    @Override
    public final boolean onPreDraw() {
        int i;
        View view = this.a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        wg1 wg1Var = this.c.n;
        int measuredHeight = wg1Var.w.getMeasuredHeight();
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
        if (view2 instanceof bd2) {
            ((bd2) view).D3(i2, measuredHeight2 - i2, (wg1Var.Y.getHeightWithKeyboard() - hm.L(48.0f)) - wg1Var.w.getTop(), 0.0f, (view.getY() + wg1.w0(wg1Var).getMeasuredHeight()) - wg1Var.Y.getBackgroundTranslationY(), wg1Var.Y.getMeasuredWidth(), wg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
            return true;
        } else if ((view2 instanceof dm1) && wg1.x0(wg1Var) != null && wg1Var.Y != null) {
            ((dm1) view).k0((view.getY() + wg1.y0(wg1Var).getMeasuredHeight()) - wg1Var.Y.getBackgroundTranslationY(), wg1Var.Y.getBackgroundSizeY());
            return true;
        } else {
            return true;
        }
    }
}
