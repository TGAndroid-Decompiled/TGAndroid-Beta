package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class p86 implements d47, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public j37 c;
    public ExpandedMenuView d;
    public c47 e;
    public o86 f;

    public p86(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(qgb qgbVar) {
        boolean hasVisibleItems = qgbVar.hasVisibleItems();
        Context context = qgbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = qgbVar;
        dd ddVar = new dd(context, (byte) 0);
        pc pcVar = (pc) ddVar.c;
        p86 p86Var = new p86(pcVar.a);
        obj.c = p86Var;
        p86Var.e = obj;
        qgbVar.b(p86Var, context);
        p86 p86Var2 = obj.c;
        o86 o86Var = p86Var2.f;
        if (o86Var == null) {
            o86Var = new o86(p86Var2);
            p86Var2.f = o86Var;
        }
        pcVar.i = o86Var;
        pcVar.j = obj;
        View view = qgbVar.o;
        if (view != null) {
            pcVar.e = view;
        } else {
            pcVar.c = qgbVar.n;
            pcVar.d = qgbVar.m;
        }
        pcVar.h = obj;
        id a0 = ddVar.a0();
        obj.b = a0;
        a0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        c47 c47Var = this.e;
        if (c47Var != null) {
            c47Var.z0(qgbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(n37 n37Var) {
        return false;
    }

    @Override
    public final void f(j37 j37Var, boolean z) {
        c47 c47Var = this.e;
        if (c47Var != null) {
            c47Var.f(j37Var, z);
        }
    }

    @Override
    public final void h(c47 c47Var) {
        throw null;
    }

    @Override
    public final boolean i(n37 n37Var) {
        return false;
    }

    @Override
    public final void j() {
        o86 o86Var = this.f;
        if (o86Var != null) {
            o86Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, j37 j37Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = j37Var;
        o86 o86Var = this.f;
        if (o86Var != null) {
            o86Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
