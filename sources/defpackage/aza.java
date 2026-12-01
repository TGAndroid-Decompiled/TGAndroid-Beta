package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class aza extends FrameLayout {
    public final int[] a;
    public final bza b;

    public aza(bza bzaVar, Context context) {
        super(context);
        this.b = bzaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        bza bzaVar = this.b;
        al5 al5Var = bzaVar.i;
        if (al5Var != null && al5Var.d.getChildCount() >= 2 && bzaVar.u != null && (frameLayout = bzaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - bzaVar.n.getTranslationX();
            float translationY = iArr[1] - bzaVar.n.getTranslationY();
            View childAt = al5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            lj5 lj5Var = bzaVar.u;
            lj5Var.setTranslationY(((translationY2 - translationY) - lj5Var.getMeasuredHeight()) - al5Var.getMeasuredHeight());
            bzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - gl.M(12.0f));
        }
    }
}
