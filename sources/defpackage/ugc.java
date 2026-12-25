package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class ugc implements vf7 {
    public bf7 a;
    public ff7 b;
    public final Toolbar c;

    public ugc(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(cxb cxbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(ff7 ff7Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof bq2) {
            ((bq2) view).onActionViewCollapsed();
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
        ff7Var.C = false;
        ff7Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(ff7 ff7Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = ff7Var.getActionView();
        toolbar.r = actionView;
        this.b = ff7Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            vgc h = Toolbar.h();
            h.a = (toolbar.H & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((vgc) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        ff7Var.C = true;
        ff7Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof bq2) {
            ((bq2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            bf7 bf7Var = this.a;
            if (bf7Var != null) {
                int size = bf7Var.f.size();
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
    public final void k(Context context, bf7 bf7Var) {
        ff7 ff7Var;
        bf7 bf7Var2 = this.a;
        if (bf7Var2 != null && (ff7Var = this.b) != null) {
            bf7Var2.d(ff7Var);
        }
        this.a = bf7Var;
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
    }
}
