package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class kb6 implements x67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public d67 c;
    public ExpandedMenuView d;
    public w67 e;
    public jb6 f;

    public kb6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(wjb wjbVar) {
        boolean hasVisibleItems = wjbVar.hasVisibleItems();
        Context context = wjbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = wjbVar;
        ld ldVar = new ld(context, (byte) 0);
        xc xcVar = (xc) ldVar.c;
        kb6 kb6Var = new kb6(xcVar.a);
        obj.c = kb6Var;
        kb6Var.e = obj;
        wjbVar.b(kb6Var, context);
        kb6 kb6Var2 = obj.c;
        jb6 jb6Var = kb6Var2.f;
        if (jb6Var == null) {
            jb6Var = new jb6(kb6Var2);
            kb6Var2.f = jb6Var;
        }
        xcVar.i = jb6Var;
        xcVar.j = obj;
        View view = wjbVar.o;
        if (view != null) {
            xcVar.e = view;
        } else {
            xcVar.c = wjbVar.n;
            xcVar.d = wjbVar.m;
        }
        xcVar.h = obj;
        qd b0 = ldVar.b0();
        obj.b = b0;
        b0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        w67 w67Var = this.e;
        if (w67Var != null) {
            w67Var.C(wjbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(h67 h67Var) {
        return false;
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
        w67 w67Var = this.e;
        if (w67Var != null) {
            w67Var.f(d67Var, z);
        }
    }

    @Override
    public final void g(w67 w67Var) {
        throw null;
    }

    @Override
    public final boolean i(h67 h67Var) {
        return false;
    }

    @Override
    public final void j() {
        jb6 jb6Var = this.f;
        if (jb6Var != null) {
            jb6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, d67 d67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = d67Var;
        jb6 jb6Var = this.f;
        if (jb6Var != null) {
            jb6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
