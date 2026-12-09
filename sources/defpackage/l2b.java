package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class l2b extends FrameLayout {
    public final int[] a;
    public final m2b b;

    public l2b(m2b m2bVar, Context context) {
        super(context);
        this.b = m2bVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        m2b m2bVar = this.b;
        mn5 mn5Var = m2bVar.i;
        if (mn5Var != null && mn5Var.d.getChildCount() >= 2 && m2bVar.u != null && (frameLayout = m2bVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - m2bVar.n.getTranslationX();
            float translationY = iArr[1] - m2bVar.n.getTranslationY();
            View childAt = mn5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            yl5 yl5Var = m2bVar.u;
            yl5Var.setTranslationY(((translationY2 - translationY) - yl5Var.getMeasuredHeight()) - mn5Var.getMeasuredHeight());
            m2bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - bm.M(12.0f));
        }
    }
}
