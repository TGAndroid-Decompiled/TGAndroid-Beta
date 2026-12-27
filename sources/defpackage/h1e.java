package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class h1e implements bg7 {
    public hf7 a;
    public lf7 b;
    public final Toolbar c;

    public h1e(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(byb bybVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean g(lf7 lf7Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof vp2) {
            ((vp2) view).onActionViewCollapsed();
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
        lf7Var.C = false;
        lf7Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(lf7 lf7Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = lf7Var.getActionView();
        toolbar.r = actionView;
        this.b = lf7Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            i1e h = Toolbar.h();
            h.a = (toolbar.H & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((i1e) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        lf7Var.C = true;
        lf7Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof vp2) {
            ((vp2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            hf7 hf7Var = this.a;
            if (hf7Var != null) {
                int size = hf7Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            g(this.b);
        }
    }

    @Override
    public final void k(Context context, hf7 hf7Var) {
        lf7 lf7Var;
        hf7 hf7Var2 = this.a;
        if (hf7Var2 != null && (lf7Var = this.b) != null) {
            hf7Var2.d(lf7Var);
        }
        this.a = hf7Var;
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
    }
}
