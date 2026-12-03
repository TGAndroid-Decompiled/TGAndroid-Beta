package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class e3c implements y67 {
    public e67 a;
    public i67 b;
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
    public final boolean d(i67 i67Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof en2) {
            ((en2) view).onActionViewCollapsed();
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
        i67Var.C = false;
        i67Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(i67 i67Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = i67Var.getActionView();
        toolbar.r = actionView;
        this.b = i67Var;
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
        i67Var.C = true;
        i67Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof en2) {
            ((en2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            e67 e67Var = this.a;
            if (e67Var != null) {
                int size = e67Var.f.size();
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
    public final void k(Context context, e67 e67Var) {
        i67 i67Var;
        e67 e67Var2 = this.a;
        if (e67Var2 != null && (i67Var = this.b) != null) {
            e67Var2.d(i67Var);
        }
        this.a = e67Var;
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
    }
}
