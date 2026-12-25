package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class qk6 implements vf7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public bf7 c;
    public ExpandedMenuView d;
    public uf7 e;
    public pk6 f;

    public qk6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(cxb cxbVar) {
        boolean hasVisibleItems = cxbVar.hasVisibleItems();
        Context context = cxbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = cxbVar;
        re reVar = new re(context);
        ce ceVar = (ce) reVar.c;
        qk6 qk6Var = new qk6(ceVar.a);
        obj.c = qk6Var;
        qk6Var.e = obj;
        cxbVar.b(qk6Var, context);
        qk6 qk6Var2 = obj.c;
        pk6 pk6Var = qk6Var2.f;
        if (pk6Var == null) {
            pk6Var = new pk6(qk6Var2);
            qk6Var2.f = pk6Var;
        }
        ceVar.i = pk6Var;
        ceVar.j = obj;
        View view = cxbVar.o;
        if (view != null) {
            ceVar.e = view;
        } else {
            ceVar.c = cxbVar.n;
            ceVar.d = cxbVar.m;
        }
        ceVar.h = obj;
        ff g0 = reVar.g0();
        obj.b = g0;
        g0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        uf7 uf7Var = this.e;
        if (uf7Var != null) {
            uf7Var.P(cxbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(ff7 ff7Var) {
        return false;
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
        uf7 uf7Var = this.e;
        if (uf7Var != null) {
            uf7Var.f(bf7Var, z);
        }
    }

    @Override
    public final void h(uf7 uf7Var) {
        throw null;
    }

    @Override
    public final boolean i(ff7 ff7Var) {
        return false;
    }

    @Override
    public final void j() {
        pk6 pk6Var = this.f;
        if (pk6Var != null) {
            pk6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, bf7 bf7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = bf7Var;
        pk6 pk6Var = this.f;
        if (pk6Var != null) {
            pk6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
