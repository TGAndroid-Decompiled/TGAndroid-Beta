package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class tza extends FrameLayout {
    public final int[] a;
    public final uza b;

    public tza(uza uzaVar, Context context) {
        super(context);
        this.b = uzaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        uza uzaVar = this.b;
        tl5 tl5Var = uzaVar.i;
        if (tl5Var != null && tl5Var.d.getChildCount() >= 2 && uzaVar.u != null && (frameLayout = uzaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - uzaVar.n.getTranslationX();
            float translationY = iArr[1] - uzaVar.n.getTranslationY();
            View childAt = tl5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            ek5 ek5Var = uzaVar.u;
            ek5Var.setTranslationY(((translationY2 - translationY) - ek5Var.getMeasuredHeight()) - tl5Var.getMeasuredHeight());
            uzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - ol.M(12.0f));
        }
    }
}
