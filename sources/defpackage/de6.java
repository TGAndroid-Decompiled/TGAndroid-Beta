package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class de6 implements f97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public l87 c;
    public ExpandedMenuView d;
    public e97 e;
    public ce6 f;

    public de6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(eob eobVar) {
        boolean hasVisibleItems = eobVar.hasVisibleItems();
        Context context = eobVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = eobVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        de6 de6Var = new de6(bdVar.a);
        obj.c = de6Var;
        de6Var.e = obj;
        eobVar.b(de6Var, context);
        de6 de6Var2 = obj.c;
        ce6 ce6Var = de6Var2.f;
        if (ce6Var == null) {
            ce6Var = new ce6(de6Var2);
            de6Var2.f = ce6Var;
        }
        bdVar.i = ce6Var;
        bdVar.j = obj;
        View view = eobVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = eobVar.n;
            bdVar.d = eobVar.m;
        }
        bdVar.h = obj;
        ee Z = qdVar.Z();
        obj.b = Z;
        Z.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        e97 e97Var = this.e;
        if (e97Var != null) {
            e97Var.I(eobVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(l87 l87Var, boolean z) {
        e97 e97Var = this.e;
        if (e97Var != null) {
            e97Var.e(l87Var, z);
        }
    }

    @Override
    public final boolean g(p87 p87Var) {
        return false;
    }

    @Override
    public final void h(e97 e97Var) {
        throw null;
    }

    @Override
    public final boolean i(p87 p87Var) {
        return false;
    }

    @Override
    public final void j() {
        ce6 ce6Var = this.f;
        if (ce6Var != null) {
            ce6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, l87 l87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = l87Var;
        ce6 ce6Var = this.f;
        if (ce6Var != null) {
            ce6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
