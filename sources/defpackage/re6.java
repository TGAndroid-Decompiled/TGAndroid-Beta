package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class re6 implements ja7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public p97 c;
    public ExpandedMenuView d;
    public ia7 e;
    public qe6 f;

    public re6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(nqb nqbVar) {
        boolean hasVisibleItems = nqbVar.hasVisibleItems();
        Context context = nqbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = nqbVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        re6 re6Var = new re6(bdVar.a);
        obj.c = re6Var;
        re6Var.e = obj;
        nqbVar.b(re6Var, context);
        re6 re6Var2 = obj.c;
        qe6 qe6Var = re6Var2.f;
        if (qe6Var == null) {
            qe6Var = new qe6(re6Var2);
            re6Var2.f = qe6Var;
        }
        bdVar.i = qe6Var;
        bdVar.j = obj;
        View view = nqbVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = nqbVar.n;
            bdVar.d = nqbVar.m;
        }
        bdVar.h = obj;
        ee a0 = qdVar.a0();
        obj.b = a0;
        a0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        ia7 ia7Var = this.e;
        if (ia7Var != null) {
            ia7Var.g0(nqbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(t97 t97Var) {
        return false;
    }

    @Override
    public final void g(p97 p97Var, boolean z) {
        ia7 ia7Var = this.e;
        if (ia7Var != null) {
            ia7Var.g(p97Var, z);
        }
    }

    @Override
    public final void h(ia7 ia7Var) {
        throw null;
    }

    @Override
    public final boolean i(t97 t97Var) {
        return false;
    }

    @Override
    public final void j() {
        qe6 qe6Var = this.f;
        if (qe6Var != null) {
            qe6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, p97 p97Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = p97Var;
        qe6 qe6Var = this.f;
        if (qe6Var != null) {
            qe6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
