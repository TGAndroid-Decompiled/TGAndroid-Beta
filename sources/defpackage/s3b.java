package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class s3b extends FrameLayout {
    public final t3b a;

    public s3b(t3b t3bVar, Context context) {
        super(context);
        this.a = t3bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        t3b t3bVar = this.a;
        go5 go5Var = t3bVar.i;
        if (go5Var != null && go5Var.d.getChildCount() >= 2 && t3bVar.u != null && t3bVar.n != null) {
            View childAt2 = go5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != t3bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t3bVar.u.getLayoutParams();
                    t3bVar.u.setTranslationY(((f2 - t3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - t3bVar.u.getMeasuredHeight());
                    t3bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - t3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                    return;
                }
            }
        }
    }
}
