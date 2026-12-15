package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class rx0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public rx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        byte b = this.a;
        int i10 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                fy0 fy0Var = (fy0) obj;
                hr0 hr0Var = fy0Var.o0;
                wx0 wx0Var = fy0Var.x;
                wx0Var.setSwipeOffsetY(wx0Var.getHeight());
                fy0Var.f.setAlpha(1.0f);
                if (fy0Var.I0 != Float.MAX_VALUE) {
                    wx0Var.setSwipeOffsetAnimationDisallowed(true);
                    wx0Var.setOffsetY(fy0Var.I0);
                    wx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                fy0Var.E.l(true, true);
                qo qoVar = new qo((int[]) null);
                qoVar.d();
                if (!fy0Var.H0 && !fy0Var.p()) {
                    pza pzaVar = new pza((Object) wx0Var, (to4) v32.c0, 0.0f);
                    qza qzaVar = new qza(0.0f);
                    qzaVar.a(0.75f);
                    qzaVar.b(500.0f);
                    pzaVar.m = qzaVar;
                    pzaVar.a(new qx0(qoVar, (byte) 0));
                    pzaVar.h();
                } else {
                    wx0Var.e(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()), false, new ct0(qoVar, (byte) 6));
                }
                wx0Var.L = true;
                if (fy0Var.f0 && hr0Var != null) {
                    hr0Var.setAlpha(0.0f);
                    hr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((p51) obj).n0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = rtc.a(searchView);
                    if (searchView.g0) {
                        i10 = resources.getDimensionPixelSize(2131165225) + resources.getDimensionPixelSize(2131165226);
                    }
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i11 = rect.left;
                    if (a) {
                        i9 = -i11;
                    } else {
                        i9 = paddingLeft - (i11 + i10);
                    }
                    searchAutoComplete.setDropDownHorizontalOffset(i9);
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + i10) - paddingLeft);
                    return;
                }
                return;
        }
    }
}
