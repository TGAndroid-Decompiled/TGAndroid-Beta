package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class s96 implements f57, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public l47 c;
    public ExpandedMenuView d;
    public e57 e;
    public r96 f;

    public s96(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(xhb xhbVar) {
        boolean hasVisibleItems = xhbVar.hasVisibleItems();
        Context context = xhbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = xhbVar;
        ed edVar = new ed(context, (byte) 0);
        qc qcVar = (qc) edVar.c;
        s96 s96Var = new s96(qcVar.a);
        obj.c = s96Var;
        s96Var.e = obj;
        xhbVar.b(s96Var, context);
        s96 s96Var2 = obj.c;
        r96 r96Var = s96Var2.f;
        if (r96Var == null) {
            r96Var = new r96(s96Var2);
            s96Var2.f = r96Var;
        }
        qcVar.i = r96Var;
        qcVar.j = obj;
        View view = xhbVar.o;
        if (view != null) {
            qcVar.e = view;
        } else {
            qcVar.c = xhbVar.n;
            qcVar.d = xhbVar.m;
        }
        qcVar.h = obj;
        jd a0 = edVar.a0();
        obj.b = a0;
        a0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        e57 e57Var = this.e;
        if (e57Var != null) {
            e57Var.x0(xhbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(p47 p47Var) {
        return false;
    }

    @Override
    public final void f(l47 l47Var, boolean z) {
        e57 e57Var = this.e;
        if (e57Var != null) {
            e57Var.f(l47Var, z);
        }
    }

    @Override
    public final void h(e57 e57Var) {
        throw null;
    }

    @Override
    public final boolean i(p47 p47Var) {
        return false;
    }

    @Override
    public final void j() {
        r96 r96Var = this.f;
        if (r96Var != null) {
            r96Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, l47 l47Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = l47Var;
        r96 r96Var = this.f;
        if (r96Var != null) {
            r96Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
