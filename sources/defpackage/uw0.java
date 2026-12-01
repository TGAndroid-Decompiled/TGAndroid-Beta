package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class uw0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public uw0(Object obj, byte b) {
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
                ix0 ix0Var = (ix0) obj;
                jq0 jq0Var = ix0Var.o0;
                zw0 zw0Var = ix0Var.x;
                zw0Var.setSwipeOffsetY(zw0Var.getHeight());
                ix0Var.f.setAlpha(1.0f);
                if (ix0Var.I0 != Float.MAX_VALUE) {
                    zw0Var.setSwipeOffsetAnimationDisallowed(true);
                    zw0Var.setOffsetY(ix0Var.I0);
                    zw0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ix0Var.E.l(true, true);
                on onVar = new on((int[]) null);
                onVar.d();
                if (!ix0Var.H0 && !ix0Var.p()) {
                    qua quaVar = new qua((Object) zw0Var, (tm4) d32.c0, 0.0f);
                    rua ruaVar = new rua(0.0f);
                    ruaVar.a(0.75f);
                    ruaVar.b(500.0f);
                    quaVar.m = ruaVar;
                    quaVar.a(new tw0(onVar, (byte) 0));
                    quaVar.h();
                } else {
                    zw0Var.e(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()), false, new gs0(onVar, (byte) 5));
                }
                zw0Var.L = true;
                if (ix0Var.f0 && jq0Var != null) {
                    jq0Var.setAlpha(0.0f);
                    jq0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((s41) obj).l0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = foc.a(searchView);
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
