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
        ul5 ul5Var = vzaVar.i;
        if (ul5Var != null && ul5Var.d.getChildCount() >= 2 && vzaVar.u != null && (frameLayout = vzaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - vzaVar.n.getTranslationX();
            float translationY = iArr[1] - vzaVar.n.getTranslationY();
            View childAt = ul5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            fk5 fk5Var = vzaVar.u;
            fk5Var.setTranslationY(((translationY2 - translationY) - fk5Var.getMeasuredHeight()) - ul5Var.getMeasuredHeight());
            vzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - ol.M(12.0f));
        }
    }
}
