package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class sk6 implements kg7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public qf7 c;
    public ExpandedMenuView d;
    public jg7 e;
    public rk6 f;

    public sk6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(hyb hybVar) {
        boolean hasVisibleItems = hybVar.hasVisibleItems();
        Context context = hybVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = hybVar;
        re reVar = new re(context);
        ce ceVar = (ce) reVar.c;
        sk6 sk6Var = new sk6(ceVar.a);
        obj.c = sk6Var;
        sk6Var.e = obj;
        hybVar.b(sk6Var, context);
        sk6 sk6Var2 = obj.c;
        rk6 rk6Var = sk6Var2.f;
        if (rk6Var == null) {
            rk6Var = new rk6(sk6Var2);
            sk6Var2.f = rk6Var;
        }
        ceVar.i = rk6Var;
        ceVar.j = obj;
        View view = hybVar.o;
        if (view != null) {
            ceVar.e = view;
        } else {
            ceVar.c = hybVar.n;
            ceVar.d = hybVar.m;
        }
        ceVar.h = obj;
        ff g0 = reVar.g0();
        obj.b = g0;
        g0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        jg7 jg7Var = this.e;
        if (jg7Var != null) {
            jg7Var.P(hybVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(uf7 uf7Var) {
        return false;
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
        jg7 jg7Var = this.e;
        if (jg7Var != null) {
            jg7Var.f(qf7Var, z);
        }
    }

    @Override
    public final void h(jg7 jg7Var) {
        throw null;
    }

    @Override
    public final boolean i(uf7 uf7Var) {
        return false;
    }

    @Override
    public final void j() {
        rk6 rk6Var = this.f;
        if (rk6Var != null) {
            rk6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, qf7 qf7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = qf7Var;
        rk6 rk6Var = this.f;
        if (rk6Var != null) {
            rk6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
