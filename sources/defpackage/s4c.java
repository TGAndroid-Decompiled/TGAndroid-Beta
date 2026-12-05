package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class s4c implements i77 {
    public o67 a;
    public s67 b;
    public final Toolbar c;

    public s4c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(jlb jlbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(s67 s67Var) {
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
        s67Var.C = false;
        s67Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(s67 s67Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = s67Var.getActionView();
        toolbar.r = actionView;
        this.b = s67Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            t4c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((t4c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        s67Var.C = true;
        s67Var.n.p(false);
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
            o67 o67Var = this.a;
            if (o67Var != null) {
                int size = o67Var.f.size();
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
    public final void k(Context context, o67 o67Var) {
        s67 s67Var;
        o67 o67Var2 = this.a;
        if (o67Var2 != null && (s67Var = this.b) != null) {
            o67Var2.d(s67Var);
        }
        this.a = o67Var;
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
    }
}
