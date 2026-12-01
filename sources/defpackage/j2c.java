package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class j2c implements e67 {
    public k57 a;
    public o57 b;
    public final Toolbar c;

    public j2c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(cjb cjbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(o57 o57Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof pm2) {
            ((pm2) view).onActionViewCollapsed();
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
        o57Var.C = false;
        o57Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(o57 o57Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = o57Var.getActionView();
        toolbar.r = actionView;
        this.b = o57Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            k2c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((k2c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        o57Var.C = true;
        o57Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof pm2) {
            ((pm2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            k57 k57Var = this.a;
            if (k57Var != null) {
                int size = k57Var.f.size();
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
    public final void k(Context context, k57 k57Var) {
        o57 o57Var;
        k57 k57Var2 = this.a;
        if (k57Var2 != null && (o57Var = this.b) != null) {
            k57Var2.d(o57Var);
        }
        this.a = k57Var;
    }

    @Override
    public final void f(k57 k57Var, boolean z) {
    }
}
