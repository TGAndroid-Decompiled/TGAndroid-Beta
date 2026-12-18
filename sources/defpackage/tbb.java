package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class tbb extends FrameLayout {
    public final ubb a;

    public tbb(ubb ubbVar, Context context) {
        super(context);
        this.a = ubbVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        ubb ubbVar = this.a;
        dt5 dt5Var = ubbVar.i;
        if (dt5Var != null && dt5Var.d.getChildCount() >= 2 && ubbVar.u != null && ubbVar.n != null) {
            View childAt2 = dt5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != ubbVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ubbVar.u.getLayoutParams();
                    ubbVar.u.setTranslationY(((f2 - ubbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - ubbVar.u.getMeasuredHeight());
                    ubbVar.u.q(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - ubbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - cm.M(12.0f));
                    return;
                }
            }
        }
    }
}
