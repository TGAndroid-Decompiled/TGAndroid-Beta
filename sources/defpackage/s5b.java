package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class s5b extends FrameLayout {
    public final t5b a;

    public s5b(t5b t5bVar, Context context) {
        super(context);
        this.a = t5bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        t5b t5bVar = this.a;
        wo5 wo5Var = t5bVar.i;
        if (wo5Var != null && wo5Var.d.getChildCount() >= 2 && t5bVar.u != null && t5bVar.n != null) {
            View childAt2 = wo5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != t5bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t5bVar.u.getLayoutParams();
                    t5bVar.u.setTranslationY(((f2 - t5bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - t5bVar.u.getMeasuredHeight());
                    t5bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - t5bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                    return;
                }
            }
        }
    }
}
