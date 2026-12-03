package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class lb6 implements y67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public e67 c;
    public ExpandedMenuView d;
    public x67 e;
    public kb6 f;

    public lb6(ContextWrapper contextWrapper) {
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
        md mdVar = new md(context, (byte) 0);
        yc ycVar = (yc) mdVar.c;
        lb6 lb6Var = new lb6(ycVar.a);
        obj.c = lb6Var;
        lb6Var.e = obj;
        wjbVar.b(lb6Var, context);
        lb6 lb6Var2 = obj.c;
        kb6 kb6Var = lb6Var2.f;
        if (kb6Var == null) {
            kb6Var = new kb6(lb6Var2);
            lb6Var2.f = kb6Var;
        }
        ycVar.i = kb6Var;
        ycVar.j = obj;
        View view = wjbVar.o;
        if (view != null) {
            ycVar.e = view;
        } else {
            ycVar.c = wjbVar.n;
            ycVar.d = wjbVar.m;
        }
        ycVar.h = obj;
        rd b0 = mdVar.b0();
        obj.b = b0;
        b0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        x67 x67Var = this.e;
        if (x67Var != null) {
            x67Var.C(wjbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d(i67 i67Var) {
        return false;
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
        x67 x67Var = this.e;
        if (x67Var != null) {
            x67Var.f(e67Var, z);
        }
    }

    @Override
    public final void g(x67 x67Var) {
        throw null;
    }

    @Override
    public final boolean i(i67 i67Var) {
        return false;
    }

    @Override
    public final void j() {
        kb6 kb6Var = this.f;
        if (kb6Var != null) {
            kb6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, e67 e67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = e67Var;
        kb6 kb6Var = this.f;
        if (kb6Var != null) {
            kb6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
