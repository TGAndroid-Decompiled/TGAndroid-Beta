package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class dz0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public dz0(Object obj, byte b) {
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
                rz0 rz0Var = (rz0) obj;
                ws0 ws0Var = rz0Var.r0;
                iz0 iz0Var = rz0Var.x;
                iz0Var.setSwipeOffsetY(iz0Var.getHeight());
                rz0Var.f.setAlpha(1.0f);
                if (rz0Var.L0 != Float.MAX_VALUE) {
                    iz0Var.setSwipeOffsetAnimationDisallowed(true);
                    iz0Var.setOffsetY(rz0Var.L0);
                    iz0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                rz0Var.H.l(true, true);
                rp rpVar = new rp((int[]) null);
                rpVar.d();
                if (!rz0Var.K0 && !rz0Var.p()) {
                    h8b h8bVar = new h8b((Object) iz0Var, (pt4) r52.f0, 0.0f);
                    i8b i8bVar = new i8b(0.0f);
                    i8bVar.a(0.75f);
                    i8bVar.b(500.0f);
                    h8bVar.m = i8bVar;
                    h8bVar.a(new cz0(rpVar, (byte) 0));
                    h8bVar.h();
                } else {
                    iz0Var.e(iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY()), false, new pu0(rpVar, (byte) 7));
                }
                iz0Var.O = true;
                if (rz0Var.i0 && ws0Var != null) {
                    ws0Var.setAlpha(0.0f);
                    ws0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((e71) obj).t0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = y4d.a(searchView);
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
