package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class jb6 implements w67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public c67 c;
    public ExpandedMenuView d;
    public v67 e;
    public ib6 f;

    public jb6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(vjb vjbVar) {
        boolean hasVisibleItems = vjbVar.hasVisibleItems();
        Context context = vjbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = vjbVar;
        ld ldVar = new ld(context, (byte) 0);
        xc xcVar = (xc) ldVar.c;
        jb6 jb6Var = new jb6(xcVar.a);
        obj.c = jb6Var;
        jb6Var.e = obj;
        vjbVar.b(jb6Var, context);
        jb6 jb6Var2 = obj.c;
        ib6 ib6Var = jb6Var2.f;
        if (ib6Var == null) {
            ib6Var = new ib6(jb6Var2);
            jb6Var2.f = ib6Var;
        }
        xcVar.i = ib6Var;
        xcVar.j = obj;
        View view = vjbVar.o;
        if (view != null) {
            xcVar.e = view;
        } else {
            xcVar.c = vjbVar.n;
            xcVar.d = vjbVar.m;
        }
        xcVar.h = obj;
        qd b0 = ldVar.b0();
        obj.b = b0;
        b0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        v67 v67Var = this.e;
        if (v67Var != null) {
            v67Var.C(vjbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(g67 g67Var) {
        return false;
    }

    @Override
    public final void f(c67 c67Var, boolean z) {
        v67 v67Var = this.e;
        if (v67Var != null) {
            v67Var.f(c67Var, z);
        }
    }

    @Override
    public final void g(v67 v67Var) {
        throw null;
    }

    @Override
    public final boolean i(g67 g67Var) {
        return false;
    }

    @Override
    public final void j() {
        ib6 ib6Var = this.f;
        if (ib6Var != null) {
            ib6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, c67 c67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = c67Var;
        ib6 ib6Var = this.f;
        if (ib6Var != null) {
            ib6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
