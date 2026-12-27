package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class kdb extends FrameLayout {
    public final ldb a;

    public kdb(ldb ldbVar, Context context) {
        super(context);
        this.a = ldbVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        ldb ldbVar = this.a;
        bu5 bu5Var = ldbVar.i;
        if (bu5Var != null && bu5Var.d.getChildCount() >= 2 && ldbVar.u != null && ldbVar.n != null) {
            View childAt2 = bu5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != ldbVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ldbVar.u.getLayoutParams();
                    ldbVar.u.setTranslationY(((f2 - ldbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - ldbVar.u.getMeasuredHeight());
                    ldbVar.u.q(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - ldbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - an.M(12.0f));
                    return;
                }
            }
        }
    }
}
