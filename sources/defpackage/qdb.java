package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class qdb extends FrameLayout {
    public final rdb a;

    public qdb(rdb rdbVar, Context context) {
        super(context);
        this.a = rdbVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        rdb rdbVar = this.a;
        ku5 ku5Var = rdbVar.i;
        if (ku5Var != null && ku5Var.d.getChildCount() >= 2 && rdbVar.u != null && rdbVar.n != null) {
            View childAt2 = ku5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != rdbVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rdbVar.u.getLayoutParams();
                    rdbVar.u.setTranslationY(((f2 - rdbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - rdbVar.u.getMeasuredHeight());
                    rdbVar.u.q(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - rdbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - cn.M(12.0f));
                    return;
                }
            }
        }
    }
}
