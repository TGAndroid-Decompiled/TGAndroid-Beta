package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.ui.ActionBar.a;
public final class fo8 extends NestedScrollView {
    public View c0;
    public final mo8 d0;

    public fo8(mo8 mo8Var, Activity activity) {
        super(activity);
        this.d0 = mo8Var;
    }

    @Override
    public final int c(Rect rect) {
        if (this.c0 != null && this.d0.m1.getTop() == getPaddingTop()) {
            int c = super.c(rect);
            int currentActionBarHeight = a.getCurrentActionBarHeight() - (((this.c0.getTop() - getScrollY()) + rect.top) + c);
            if (currentActionBarHeight > 0) {
                return j19.C(10.0f, currentActionBarHeight, c);
            }
            return c;
        }
        return 0;
    }

    @Override
    public final void requestChildFocus(View view, View view2) {
        this.c0 = view2;
        super.requestChildFocus(view, view2);
    }
}
