package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.ui.ActionBar.a;
public final class sc8 extends NestedScrollView {
    public View c0;
    public final vc8 d0;

    public sc8(vc8 vc8Var, Activity activity) {
        super(activity);
        this.d0 = vc8Var;
    }

    @Override
    public final int e(Rect rect) {
        if (this.c0 != null && this.d0.m1.getTop() == getPaddingTop()) {
            int e = super.e(rect);
            int currentActionBarHeight = a.getCurrentActionBarHeight() - (((this.c0.getTop() - getScrollY()) + rect.top) + e);
            if (currentActionBarHeight > 0) {
                return qp8.C(10.0f, currentActionBarHeight, e);
            }
            return e;
        }
        return 0;
    }

    @Override
    public final void requestChildFocus(View view, View view2) {
        this.c0 = view2;
        super.requestChildFocus(view, view2);
    }
}
