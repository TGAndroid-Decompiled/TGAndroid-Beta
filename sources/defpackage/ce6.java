package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class ce6 implements e97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public k87 c;
    public ExpandedMenuView d;
    public d97 e;
    public be6 f;

    public ce6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(bob bobVar) {
        boolean hasVisibleItems = bobVar.hasVisibleItems();
        Context context = bobVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = bobVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        ce6 ce6Var = new ce6(bdVar.a);
        obj.c = ce6Var;
        ce6Var.e = obj;
        bobVar.b(ce6Var, context);
        ce6 ce6Var2 = obj.c;
        be6 be6Var = ce6Var2.f;
        if (be6Var == null) {
            be6Var = new be6(ce6Var2);
            ce6Var2.f = be6Var;
        }
        bdVar.i = be6Var;
        bdVar.j = obj;
        View view = bobVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = bobVar.n;
            bdVar.d = bobVar.m;
        }
        bdVar.h = obj;
        ee Z = qdVar.Z();
        obj.b = Z;
        Z.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        d97 d97Var = this.e;
        if (d97Var != null) {
            d97Var.I(bobVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(k87 k87Var, boolean z) {
        d97 d97Var = this.e;
        if (d97Var != null) {
            d97Var.e(k87Var, z);
        }
    }

    @Override
    public final boolean g(o87 o87Var) {
        return false;
    }

    @Override
    public final void h(d97 d97Var) {
        throw null;
    }

    @Override
    public final boolean i(o87 o87Var) {
        return false;
    }

    @Override
    public final void j() {
        be6 be6Var = this.f;
        if (be6Var != null) {
            be6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, k87 k87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = k87Var;
        be6 be6Var = this.f;
        if (be6Var != null) {
            be6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
