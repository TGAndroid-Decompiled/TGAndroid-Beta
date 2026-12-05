package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class h1b extends FrameLayout {
    public final int[] a;
    public final i1b b;

    public h1b(i1b i1bVar, Context context) {
        super(context);
        this.b = i1bVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        i1b i1bVar = this.b;
        cm5 cm5Var = i1bVar.i;
        if (cm5Var != null && cm5Var.d.getChildCount() >= 2 && i1bVar.u != null && (frameLayout = i1bVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - i1bVar.n.getTranslationX();
            float translationY = iArr[1] - i1bVar.n.getTranslationY();
            View childAt = cm5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            ok5 ok5Var = i1bVar.u;
            ok5Var.setTranslationY(((translationY2 - translationY) - ok5Var.getMeasuredHeight()) - cm5Var.getMeasuredHeight());
            i1bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - pl.M(12.0f));
        }
    }
}
