package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class ive implements ja7 {
    public p97 a;
    public t97 b;
    public final Toolbar c;

    public ive(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(nob nobVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(t97 t97Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof hn2) {
            ((hn2) view).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.b0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        t97Var.C = false;
        t97Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(t97 t97Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = t97Var.getActionView();
        toolbar.r = actionView;
        this.b = t97Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            jve h = Toolbar.h();
            h.a = (toolbar.H & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((jve) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        t97Var.C = true;
        t97Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof hn2) {
            ((hn2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            p97 p97Var = this.a;
            if (p97Var != null) {
                int size = p97Var.f.size();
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
    public final void k(Context context, p97 p97Var) {
        t97 t97Var;
        p97 p97Var2 = this.a;
        if (p97Var2 != null && (t97Var = this.b) != null) {
            p97Var2.d(t97Var);
        }
        this.a = p97Var;
    }

    @Override
    public final void e(p97 p97Var, boolean z) {
    }
}
