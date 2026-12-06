package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class q1b extends FrameLayout {
    public final int[] a;
    public final r1b b;

    public q1b(r1b r1bVar, Context context) {
        super(context);
        this.b = r1bVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        r1b r1bVar = this.b;
        im5 im5Var = r1bVar.i;
        if (im5Var != null && im5Var.d.getChildCount() >= 2 && r1bVar.u != null && (frameLayout = r1bVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - r1bVar.n.getTranslationX();
            float translationY = iArr[1] - r1bVar.n.getTranslationY();
            View childAt = im5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            uk5 uk5Var = r1bVar.u;
            uk5Var.setTranslationY(((translationY2 - translationY) - uk5Var.getMeasuredHeight()) - im5Var.getMeasuredHeight());
            r1bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - ul.M(12.0f));
        }
    }
}
