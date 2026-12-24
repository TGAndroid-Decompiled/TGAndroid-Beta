package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class ez0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public ez0(Object obj, byte b) {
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
                sz0 sz0Var = (sz0) obj;
                xs0 xs0Var = sz0Var.r0;
                jz0 jz0Var = sz0Var.x;
                jz0Var.setSwipeOffsetY(jz0Var.getHeight());
                sz0Var.f.setAlpha(1.0f);
                if (sz0Var.L0 != Float.MAX_VALUE) {
                    jz0Var.setSwipeOffsetAnimationDisallowed(true);
                    jz0Var.setOffsetY(sz0Var.L0);
                    jz0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                sz0Var.H.l(true, true);
                rp rpVar = new rp((int[]) null);
                rpVar.d();
                if (!sz0Var.K0 && !sz0Var.p()) {
                    g9b g9bVar = new g9b((Object) jz0Var, (rt4) t52.f0, 0.0f);
                    h9b h9bVar = new h9b(0.0f);
                    h9bVar.a(0.75f);
                    h9bVar.b(500.0f);
                    g9bVar.m = h9bVar;
                    g9bVar.a(new dz0(rpVar, (byte) 0));
                    g9bVar.h();
                } else {
                    jz0Var.e(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()), false, new qu0(rpVar, (byte) 7));
                }
                jz0Var.O = true;
                if (sz0Var.i0 && xs0Var != null) {
                    xs0Var.setAlpha(0.0f);
                    xs0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((g71) obj).t0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = j6d.a(searchView);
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
