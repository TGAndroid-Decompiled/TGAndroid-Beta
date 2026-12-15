package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class fe6 implements h97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public n87 c;
    public ExpandedMenuView d;
    public g97 e;
    public ee6 f;

    public fe6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(gob gobVar) {
        boolean hasVisibleItems = gobVar.hasVisibleItems();
        Context context = gobVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = gobVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        fe6 fe6Var = new fe6(bdVar.a);
        obj.c = fe6Var;
        fe6Var.e = obj;
        gobVar.b(fe6Var, context);
        fe6 fe6Var2 = obj.c;
        ee6 ee6Var = fe6Var2.f;
        if (ee6Var == null) {
            ee6Var = new ee6(fe6Var2);
            fe6Var2.f = ee6Var;
        }
        bdVar.i = ee6Var;
        bdVar.j = obj;
        View view = gobVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = gobVar.n;
            bdVar.d = gobVar.m;
        }
        bdVar.h = obj;
        ee Z = qdVar.Z();
        obj.b = Z;
        Z.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        g97 g97Var = this.e;
        if (g97Var != null) {
            g97Var.I(gobVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(n87 n87Var, boolean z) {
        g97 g97Var = this.e;
        if (g97Var != null) {
            g97Var.e(n87Var, z);
        }
    }

    @Override
    public final boolean g(r87 r87Var) {
        return false;
    }

    @Override
    public final void h(g97 g97Var) {
        throw null;
    }

    @Override
    public final boolean i(r87 r87Var) {
        return false;
    }

    @Override
    public final void j() {
        ee6 ee6Var = this.f;
        if (ee6Var != null) {
            ee6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, n87 n87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = n87Var;
        ee6 ee6Var = this.f;
        if (ee6Var != null) {
            ee6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
