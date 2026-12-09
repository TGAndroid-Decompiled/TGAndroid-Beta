package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class t5c implements s87 {
    public y77 a;
    public c87 b;
    public final Toolbar c;

    public t5c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(nmb nmbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean f(c87 c87Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof mn2) {
            ((mn2) view).onActionViewCollapsed();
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
        c87Var.C = false;
        c87Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(c87 c87Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = c87Var.getActionView();
        toolbar.r = actionView;
        this.b = c87Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            u5c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((u5c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        c87Var.C = true;
        c87Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof mn2) {
            ((mn2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            y77 y77Var = this.a;
            if (y77Var != null) {
                int size = y77Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            f(this.b);
        }
    }

    @Override
    public final void k(Context context, y77 y77Var) {
        c87 c87Var;
        y77 y77Var2 = this.a;
        if (y77Var2 != null && (c87Var = this.b) != null) {
            y77Var2.d(c87Var);
        }
        this.a = y77Var;
    }

    @Override
    public final void e(y77 y77Var, boolean z) {
    }
}
