package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class e3c implements x67 {
    public d67 a;
    public h67 b;
    public final Toolbar c;

    public e3c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(wjb wjbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(h67 h67Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof dn2) {
            ((dn2) view).onActionViewCollapsed();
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
        h67Var.C = false;
        h67Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(h67 h67Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = h67Var.getActionView();
        toolbar.r = actionView;
        this.b = h67Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            f3c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((f3c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        h67Var.C = true;
        h67Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof dn2) {
            ((dn2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            d67 d67Var = this.a;
            if (d67Var != null) {
                int size = d67Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            d(this.b);
        }
    }

    @Override
    public final void k(Context context, d67 d67Var) {
        h67 h67Var;
        d67 d67Var2 = this.a;
        if (d67Var2 != null && (h67Var = this.b) != null) {
            d67Var2.d(h67Var);
        }
        this.a = d67Var;
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
    }
}
