package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class mx0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public mx0(Object obj, byte b) {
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
                ay0 ay0Var = (ay0) obj;
                br0 br0Var = ay0Var.o0;
                rx0 rx0Var = ay0Var.x;
                rx0Var.setSwipeOffsetY(rx0Var.getHeight());
                ay0Var.f.setAlpha(1.0f);
                if (ay0Var.I0 != Float.MAX_VALUE) {
                    rx0Var.setSwipeOffsetAnimationDisallowed(true);
                    rx0Var.setOffsetY(ay0Var.I0);
                    rx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ay0Var.E.l(true, true);
                io ioVar = new io((int[]) null);
                ioVar.d();
                if (!ay0Var.H0 && !ay0Var.p()) {
                    jxa jxaVar = new jxa((Object) rx0Var, (yn4) v32.c0, 0.0f);
                    kxa kxaVar = new kxa(0.0f);
                    kxaVar.a(0.75f);
                    kxaVar.b(500.0f);
                    jxaVar.m = kxaVar;
                    jxaVar.a(new lx0(ioVar, (byte) 0));
                    jxaVar.h();
                } else {
                    rx0Var.e(rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY()), false, new ys0(ioVar, (byte) 5));
                }
                rx0Var.L = true;
                if (ay0Var.f0 && br0Var != null) {
                    br0Var.setAlpha(0.0f);
                    br0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((k51) obj).m0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = drc.a(searchView);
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
