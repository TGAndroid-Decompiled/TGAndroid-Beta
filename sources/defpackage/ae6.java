package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class ae6 implements b97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public h87 c;
    public ExpandedMenuView d;
    public a97 e;
    public zd6 f;

    public ae6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(unb unbVar) {
        boolean hasVisibleItems = unbVar.hasVisibleItems();
        Context context = unbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = unbVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        ae6 ae6Var = new ae6(bdVar.a);
        obj.c = ae6Var;
        ae6Var.e = obj;
        unbVar.b(ae6Var, context);
        ae6 ae6Var2 = obj.c;
        zd6 zd6Var = ae6Var2.f;
        if (zd6Var == null) {
            zd6Var = new zd6(ae6Var2);
            ae6Var2.f = zd6Var;
        }
        bdVar.i = zd6Var;
        bdVar.j = obj;
        View view = unbVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = unbVar.n;
            bdVar.d = unbVar.m;
        }
        bdVar.h = obj;
        ee Z = qdVar.Z();
        obj.b = Z;
        Z.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        a97 a97Var = this.e;
        if (a97Var != null) {
            a97Var.I(unbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(h87 h87Var, boolean z) {
        a97 a97Var = this.e;
        if (a97Var != null) {
            a97Var.e(h87Var, z);
        }
    }

    @Override
    public final boolean g(l87 l87Var) {
        return false;
    }

    @Override
    public final void h(a97 a97Var) {
        throw null;
    }

    @Override
    public final boolean i(l87 l87Var) {
        return false;
    }

    @Override
    public final void j() {
        zd6 zd6Var = this.f;
        if (zd6Var != null) {
            zd6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, h87 h87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = h87Var;
        zd6 zd6Var = this.f;
        if (zd6Var != null) {
            zd6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
