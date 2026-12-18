package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class fy0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public fy0(Object obj, byte b) {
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
                ty0 ty0Var = (ty0) obj;
                xr0 xr0Var = ty0Var.r0;
                ky0 ky0Var = ty0Var.x;
                ky0Var.setSwipeOffsetY(ky0Var.getHeight());
                ty0Var.f.setAlpha(1.0f);
                if (ty0Var.L0 != Float.MAX_VALUE) {
                    ky0Var.setSwipeOffsetAnimationDisallowed(true);
                    ky0Var.setOffsetY(ty0Var.L0);
                    ky0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ty0Var.H.l(true, true);
                ro roVar = new ro((int[]) null);
                roVar.d();
                if (!ty0Var.K0 && !ty0Var.p()) {
                    j7b j7bVar = new j7b((Object) ky0Var, (ls4) w42.f0, 0.0f);
                    k7b k7bVar = new k7b(0.0f);
                    k7bVar.a(0.75f);
                    k7bVar.b(500.0f);
                    j7bVar.m = k7bVar;
                    j7bVar.a(new ey0(roVar, (byte) 0));
                    j7bVar.h();
                } else {
                    ky0Var.e(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()), false, new rt0(roVar, (byte) 5));
                }
                ky0Var.O = true;
                if (ty0Var.i0 && xr0Var != null) {
                    xr0Var.setAlpha(0.0f);
                    xr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((g61) obj).t0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = z3d.a(searchView);
                    if (searchView.j0) {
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
