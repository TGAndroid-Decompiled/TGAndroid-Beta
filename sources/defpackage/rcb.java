package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class rcb extends FrameLayout {
    public final scb a;

    public rcb(scb scbVar, Context context) {
        super(context);
        this.a = scbVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        scb scbVar = this.a;
        gu5 gu5Var = scbVar.i;
        if (gu5Var != null && gu5Var.d.getChildCount() >= 2 && scbVar.u != null && scbVar.n != null) {
            View childAt2 = gu5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != scbVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) scbVar.u.getLayoutParams();
                    scbVar.u.setTranslationY(((f2 - scbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - scbVar.u.getMeasuredHeight());
                    scbVar.u.q(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - scbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - cn.M(12.0f));
                    return;
                }
            }
        }
    }
}
