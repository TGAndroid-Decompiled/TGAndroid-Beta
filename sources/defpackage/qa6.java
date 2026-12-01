package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class qa6 implements d67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public j57 c;
    public ExpandedMenuView d;
    public c67 e;
    public pa6 f;

    public qa6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(djb djbVar) {
        boolean hasVisibleItems = djbVar.hasVisibleItems();
        Context context = djbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = djbVar;
        dd ddVar = new dd(context, (byte) 0);
        pc pcVar = (pc) ddVar.c;
        qa6 qa6Var = new qa6(pcVar.a);
        obj.c = qa6Var;
        qa6Var.e = obj;
        djbVar.b(qa6Var, context);
        qa6 qa6Var2 = obj.c;
        pa6 pa6Var = qa6Var2.f;
        if (pa6Var == null) {
            pa6Var = new pa6(qa6Var2);
            qa6Var2.f = pa6Var;
        }
        pcVar.i = pa6Var;
        pcVar.j = obj;
        View view = djbVar.o;
        if (view != null) {
            pcVar.e = view;
        } else {
            pcVar.c = djbVar.n;
            pcVar.d = djbVar.m;
        }
        pcVar.h = obj;
        id b0 = ddVar.b0();
        obj.b = b0;
        b0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        c67 c67Var = this.e;
        if (c67Var != null) {
            c67Var.L(djbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(n57 n57Var) {
        return false;
    }

    @Override
    public final void f(j57 j57Var, boolean z) {
        c67 c67Var = this.e;
        if (c67Var != null) {
            c67Var.f(j57Var, z);
        }
    }

    @Override
    public final void g(c67 c67Var) {
        throw null;
    }

    @Override
    public final boolean i(n57 n57Var) {
        return false;
    }

    @Override
    public final void j() {
        pa6 pa6Var = this.f;
        if (pa6Var != null) {
            pa6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, j57 j57Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = j57Var;
        pa6 pa6Var = this.f;
        if (pa6Var != null) {
            pa6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
