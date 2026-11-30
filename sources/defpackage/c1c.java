package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class c1c implements f57 {
    public l47 a;
    public p47 b;
    public final Toolbar c;

    public c1c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(xhb xhbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(p47 p47Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof wl2) {
            ((wl2) view).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.V;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        p47Var.C = false;
        p47Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(p47 p47Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = p47Var.getActionView();
        toolbar.r = actionView;
        this.b = p47Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            d1c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((d1c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        p47Var.C = true;
        p47Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof wl2) {
            ((wl2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            l47 l47Var = this.a;
            if (l47Var != null) {
                int size = l47Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            e(this.b);
        }
    }

    @Override
    public final void k(Context context, l47 l47Var) {
        p47 p47Var;
        l47 l47Var2 = this.a;
        if (l47Var2 != null && (p47Var = this.b) != null) {
            l47Var2.d(p47Var);
        }
        this.a = l47Var;
    }

    @Override
    public final void f(l47 l47Var, boolean z) {
    }
}
