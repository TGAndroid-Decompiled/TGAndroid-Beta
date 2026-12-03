package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class gx0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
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
                ux0 ux0Var = (ux0) obj;
                vq0 vq0Var = ux0Var.o0;
                lx0 lx0Var = ux0Var.x;
                lx0Var.setSwipeOffsetY(lx0Var.getHeight());
                ux0Var.f.setAlpha(1.0f);
                if (ux0Var.I0 != Float.MAX_VALUE) {
                    lx0Var.setSwipeOffsetAnimationDisallowed(true);
                    lx0Var.setOffsetY(ux0Var.I0);
                    lx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ux0Var.E.l(true, true);
                bo boVar = new bo((int[]) null);
                boVar.d();
                if (!ux0Var.H0 && !ux0Var.p()) {
                    mva mvaVar = new mva((Object) lx0Var, (mn4) q32.c0, 0.0f);
                    nva nvaVar = new nva(0.0f);
                    nvaVar.a(0.75f);
                    nvaVar.b(500.0f);
                    mvaVar.m = nvaVar;
                    mvaVar.a(new fx0(boVar, (byte) 0));
                    mvaVar.h();
                } else {
                    lx0Var.e(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()), false, new ss0(boVar, (byte) 5));
                }
                lx0Var.L = true;
                if (ux0Var.f0 && vq0Var != null) {
                    vq0Var.setAlpha(0.0f);
                    vq0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((e51) obj).m0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = gpc.a(searchView);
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
