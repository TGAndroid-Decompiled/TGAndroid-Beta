package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class he6 implements d97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public j87 c;
    public ExpandedMenuView d;
    public c97 e;
    public ge6 f;

    public he6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(fmb fmbVar) {
        boolean hasVisibleItems = fmbVar.hasVisibleItems();
        Context context = fmbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = fmbVar;
        ne neVar = new ne(context);
        yd ydVar = (yd) neVar.c;
        he6 he6Var = new he6(ydVar.a);
        obj.c = he6Var;
        he6Var.e = obj;
        fmbVar.b(he6Var, context);
        he6 he6Var2 = obj.c;
        ge6 ge6Var = he6Var2.f;
        if (ge6Var == null) {
            ge6Var = new ge6(he6Var2);
            he6Var2.f = ge6Var;
        }
        ydVar.i = ge6Var;
        ydVar.j = obj;
        View view = fmbVar.o;
        if (view != null) {
            ydVar.e = view;
        } else {
            ydVar.c = fmbVar.n;
            ydVar.d = fmbVar.m;
        }
        ydVar.h = obj;
        af r = neVar.r();
        obj.b = r;
        r.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        c97 c97Var = this.e;
        if (c97Var != null) {
            c97Var.A0(fmbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(n87 n87Var) {
        return false;
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        c97 c97Var = this.e;
        if (c97Var != null) {
            c97Var.e(j87Var, z);
        }
    }

    @Override
    public final void h(c97 c97Var) {
        throw null;
    }

    @Override
    public final boolean i(n87 n87Var) {
        return false;
    }

    @Override
    public final void j() {
        ge6 ge6Var = this.f;
        if (ge6Var != null) {
            ge6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, j87 j87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = j87Var;
        ge6 ge6Var = this.f;
        if (ge6Var != null) {
            ge6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
