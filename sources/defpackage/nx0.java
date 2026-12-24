package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class nx0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public nx0(Object obj, byte b) {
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
                by0 by0Var = (by0) obj;
                fr0 fr0Var = by0Var.o0;
                sx0 sx0Var = by0Var.x;
                sx0Var.setSwipeOffsetY(sx0Var.getHeight());
                by0Var.f.setAlpha(1.0f);
                if (by0Var.I0 != Float.MAX_VALUE) {
                    sx0Var.setSwipeOffsetAnimationDisallowed(true);
                    sx0Var.setOffsetY(by0Var.I0);
                    sx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                by0Var.E.l(true, true);
                qo qoVar = new qo((int[]) null);
                qoVar.d();
                if (!by0Var.H0 && !by0Var.p()) {
                    l1b l1bVar = new l1b((Object) sx0Var, (ro4) o32.c0, 0.0f);
                    m1b m1bVar = new m1b(0.0f);
                    m1bVar.a(0.75f);
                    m1bVar.b(500.0f);
                    l1bVar.m = m1bVar;
                    l1bVar.a(new mx0(qoVar, (byte) 0));
                    l1bVar.h();
                } else {
                    sx0Var.e(sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY()), false, new ys0(qoVar, (byte) 6));
                }
                sx0Var.L = true;
                if (by0Var.f0 && fr0Var != null) {
                    fr0Var.setAlpha(0.0f);
                    fr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((m51) obj).m0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = ywc.a(searchView);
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
