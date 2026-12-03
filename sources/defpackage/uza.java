package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class uza extends FrameLayout {
    public final int[] a;
    public final vza b;

    public uza(vza vzaVar, Context context) {
        super(context);
        this.b = vzaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        vza vzaVar = this.b;
        vl5 vl5Var = vzaVar.i;
        if (vl5Var != null && vl5Var.d.getChildCount() >= 2 && vzaVar.u != null && (frameLayout = vzaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - vzaVar.n.getTranslationX();
            float translationY = iArr[1] - vzaVar.n.getTranslationY();
            View childAt = vl5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            gk5 gk5Var = vzaVar.u;
            gk5Var.setTranslationY(((translationY2 - translationY) - gk5Var.getMeasuredHeight()) - vl5Var.getMeasuredHeight());
            vzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - pl.M(12.0f));
        }
    }
}
