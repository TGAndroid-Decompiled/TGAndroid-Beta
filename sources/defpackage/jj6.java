package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class jj6 implements xe7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public de7 c;
    public ExpandedMenuView d;
    public we7 e;
    public ij6 f;

    public jj6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(gwb gwbVar) {
        boolean hasVisibleItems = gwbVar.hasVisibleItems();
        Context context = gwbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = gwbVar;
        rd rdVar = new rd(context);
        bd bdVar = (bd) rdVar.c;
        jj6 jj6Var = new jj6(bdVar.a);
        obj.c = jj6Var;
        jj6Var.e = obj;
        gwbVar.b(jj6Var, context);
        jj6 jj6Var2 = obj.c;
        ij6 ij6Var = jj6Var2.f;
        if (ij6Var == null) {
            ij6Var = new ij6(jj6Var2);
            jj6Var2.f = ij6Var;
        }
        bdVar.i = ij6Var;
        bdVar.j = obj;
        View view = gwbVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = gwbVar.n;
            bdVar.d = gwbVar.m;
        }
        bdVar.h = obj;
        fe f0 = rdVar.f0();
        obj.b = f0;
        f0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        we7 we7Var = this.e;
        if (we7Var != null) {
            we7Var.P(gwbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(he7 he7Var) {
        return false;
    }

    @Override
    public final void f(de7 de7Var, boolean z) {
        we7 we7Var = this.e;
        if (we7Var != null) {
            we7Var.f(de7Var, z);
        }
    }

    @Override
    public final void h(we7 we7Var) {
        throw null;
    }

    @Override
    public final boolean i(he7 he7Var) {
        return false;
    }

    @Override
    public final void j() {
        ij6 ij6Var = this.f;
        if (ij6Var != null) {
            ij6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, de7 de7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = de7Var;
        ij6 ij6Var = this.f;
        if (ij6Var != null) {
            ij6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
