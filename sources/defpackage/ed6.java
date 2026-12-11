package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class ed6 implements g87, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public m77 c;
    public ExpandedMenuView d;
    public f87 e;
    public dd6 f;

    public ed6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(imb imbVar) {
        boolean hasVisibleItems = imbVar.hasVisibleItems();
        Context context = imbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = imbVar;
        pd pdVar = new pd(context, (byte) 0);
        ad adVar = (ad) pdVar.c;
        ed6 ed6Var = new ed6(adVar.a);
        obj.c = ed6Var;
        ed6Var.e = obj;
        imbVar.b(ed6Var, context);
        ed6 ed6Var2 = obj.c;
        dd6 dd6Var = ed6Var2.f;
        if (dd6Var == null) {
            dd6Var = new dd6(ed6Var2);
            ed6Var2.f = dd6Var;
        }
        adVar.i = dd6Var;
        adVar.j = obj;
        View view = imbVar.o;
        if (view != null) {
            adVar.e = view;
        } else {
            adVar.c = imbVar.n;
            adVar.d = imbVar.m;
        }
        adVar.h = obj;
        de a0 = pdVar.a0();
        obj.b = a0;
        a0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        f87 f87Var = this.e;
        if (f87Var != null) {
            f87Var.K(imbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
        f87 f87Var = this.e;
        if (f87Var != null) {
            f87Var.e(m77Var, z);
        }
    }

    @Override
    public final boolean g(q77 q77Var) {
        return false;
    }

    @Override
    public final void h(f87 f87Var) {
        throw null;
    }

    @Override
    public final boolean i(q77 q77Var) {
        return false;
    }

    @Override
    public final void j() {
        dd6 dd6Var = this.f;
        if (dd6Var != null) {
            dd6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, m77 m77Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = m77Var;
        dd6 dd6Var = this.f;
        if (dd6Var != null) {
            dd6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
