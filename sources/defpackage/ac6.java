package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class ac6 implements o77, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public u67 c;
    public ExpandedMenuView d;
    public n77 e;
    public zb6 f;

    public ac6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(rlb rlbVar) {
        boolean hasVisibleItems = rlbVar.hasVisibleItems();
        Context context = rlbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = rlbVar;
        rd rdVar = new rd(context, (byte) 0);
        ad adVar = (ad) rdVar.c;
        ac6 ac6Var = new ac6(adVar.a);
        obj.c = ac6Var;
        ac6Var.e = obj;
        rlbVar.b(ac6Var, context);
        ac6 ac6Var2 = obj.c;
        zb6 zb6Var = ac6Var2.f;
        if (zb6Var == null) {
            zb6Var = new zb6(ac6Var2);
            ac6Var2.f = zb6Var;
        }
        adVar.i = zb6Var;
        adVar.j = obj;
        View view = rlbVar.o;
        if (view != null) {
            adVar.e = view;
        } else {
            adVar.c = rlbVar.n;
            adVar.d = rlbVar.m;
        }
        adVar.h = obj;
        xd a0 = rdVar.a0();
        obj.b = a0;
        a0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        n77 n77Var = this.e;
        if (n77Var != null) {
            n77Var.I0(rlbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
        n77 n77Var = this.e;
        if (n77Var != null) {
            n77Var.e(u67Var, z);
        }
    }

    @Override
    public final boolean f(y67 y67Var) {
        return false;
    }

    @Override
    public final void h(n77 n77Var) {
        throw null;
    }

    @Override
    public final boolean i(y67 y67Var) {
        return false;
    }

    @Override
    public final void j() {
        zb6 zb6Var = this.f;
        if (zb6Var != null) {
            zb6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, u67 u67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = u67Var;
        zb6 zb6Var = this.f;
        if (zb6Var != null) {
            zb6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
