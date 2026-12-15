package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class n7c implements e97 {
    public k87 a;
    public o87 b;
    public final Toolbar c;

    public n7c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(bob bobVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean g(o87 o87Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof yn2) {
            ((yn2) view).onActionViewCollapsed();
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
        o87Var.C = false;
        o87Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(o87 o87Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = o87Var.getActionView();
        toolbar.r = actionView;
        this.b = o87Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            o7c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((o7c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        o87Var.C = true;
        o87Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof yn2) {
            ((yn2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            k87 k87Var = this.a;
            if (k87Var != null) {
                int size = k87Var.f.size();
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
    public final void k(Context context, k87 k87Var) {
        o87 o87Var;
        k87 k87Var2 = this.a;
        if (k87Var2 != null && (o87Var = this.b) != null) {
            k87Var2.d(o87Var);
        }
        this.a = k87Var;
    }

    @Override
    public final void e(k87 k87Var, boolean z) {
    }
}
