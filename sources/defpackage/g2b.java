package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class g2b extends FrameLayout {
    public final h2b a;

    public g2b(h2b h2bVar, Context context) {
        super(context);
        this.a = h2bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        h2b h2bVar = this.a;
        ln5 ln5Var = h2bVar.i;
        if (ln5Var != null && ln5Var.d.getChildCount() >= 2 && h2bVar.u != null && h2bVar.n != null) {
            View childAt2 = ln5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != h2bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h2bVar.u.getLayoutParams();
                    h2bVar.u.setTranslationY(((f2 - h2bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - h2bVar.u.getMeasuredHeight());
                    h2bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - h2bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - am.M(12.0f));
                    return;
                }
            }
        }
    }
}
