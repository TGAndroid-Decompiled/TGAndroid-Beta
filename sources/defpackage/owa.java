package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class owa extends FrameLayout {
    public final int[] a;
    public final pwa b;

    public owa(pwa pwaVar, Context context) {
        super(context);
        this.b = pwaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        pwa pwaVar = this.b;
        yi5 yi5Var = pwaVar.i;
        if (yi5Var != null && yi5Var.d.getChildCount() >= 2 && pwaVar.u != null && (frameLayout = pwaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - pwaVar.n.getTranslationX();
            float translationY = iArr[1] - pwaVar.n.getTranslationY();
            View childAt = yi5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            jh5 jh5Var = pwaVar.u;
            jh5Var.setTranslationY(((translationY2 - translationY) - jh5Var.getMeasuredHeight()) - yi5Var.getMeasuredHeight());
            pwaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - gl.M(12.0f));
        }
    }
}
