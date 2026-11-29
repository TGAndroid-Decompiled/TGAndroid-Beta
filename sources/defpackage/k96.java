package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class k96 implements x47, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public d47 c;
    public ExpandedMenuView d;
    public w47 e;
    public j96 f;

    public k96(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(ahb ahbVar) {
        boolean hasVisibleItems = ahbVar.hasVisibleItems();
        Context context = ahbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = ahbVar;
        ee eeVar = new ee(context, (byte) 0);
        qd qdVar = (qd) eeVar.c;
        k96 k96Var = new k96(qdVar.a);
        obj.c = k96Var;
        k96Var.e = obj;
        ahbVar.b(k96Var, context);
        k96 k96Var2 = obj.c;
        j96 j96Var = k96Var2.f;
        if (j96Var == null) {
            j96Var = new j96(k96Var2);
            k96Var2.f = j96Var;
        }
        qdVar.i = j96Var;
        qdVar.j = obj;
        View view = ahbVar.o;
        if (view != null) {
            qdVar.e = view;
        } else {
            qdVar.c = ahbVar.n;
            qdVar.d = ahbVar.m;
        }
        qdVar.h = obj;
        je a0 = eeVar.a0();
        obj.b = a0;
        a0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        w47 w47Var = this.e;
        if (w47Var != null) {
            w47Var.x0(ahbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(h47 h47Var) {
        return false;
    }

    @Override
    public final void f(d47 d47Var, boolean z) {
        w47 w47Var = this.e;
        if (w47Var != null) {
            w47Var.f(d47Var, z);
        }
    }

    @Override
    public final void h(w47 w47Var) {
        throw null;
    }

    @Override
    public final boolean i(h47 h47Var) {
        return false;
    }

    @Override
    public final void j() {
        j96 j96Var = this.f;
        if (j96Var != null) {
            j96Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, d47 d47Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = d47Var;
        j96 j96Var = this.f;
        if (j96Var != null) {
            j96Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
