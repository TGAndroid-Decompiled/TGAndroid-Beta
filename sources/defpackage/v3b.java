package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class v3b extends FrameLayout {
    public final w3b a;

    public v3b(w3b w3bVar, Context context) {
        super(context);
        this.a = w3bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        w3b w3bVar = this.a;
        io5 io5Var = w3bVar.i;
        if (io5Var != null && io5Var.d.getChildCount() >= 2 && w3bVar.u != null && w3bVar.n != null) {
            View childAt2 = io5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != w3bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) w3bVar.u.getLayoutParams();
                    w3bVar.u.setTranslationY(((f2 - w3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - w3bVar.u.getMeasuredHeight());
                    w3bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - w3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                    return;
                }
            }
        }
    }
}
