package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class mk6 implements bg7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public hf7 c;
    public ExpandedMenuView d;
    public ag7 e;
    public lk6 f;

    public mk6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(byb bybVar) {
        boolean hasVisibleItems = bybVar.hasVisibleItems();
        Context context = bybVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = bybVar;
        re reVar = new re(context);
        ce ceVar = (ce) reVar.c;
        mk6 mk6Var = new mk6(ceVar.a);
        obj.c = mk6Var;
        mk6Var.e = obj;
        bybVar.b(mk6Var, context);
        mk6 mk6Var2 = obj.c;
        lk6 lk6Var = mk6Var2.f;
        if (lk6Var == null) {
            lk6Var = new lk6(mk6Var2);
            mk6Var2.f = lk6Var;
        }
        ceVar.i = lk6Var;
        ceVar.j = obj;
        View view = bybVar.o;
        if (view != null) {
            ceVar.e = view;
        } else {
            ceVar.c = bybVar.n;
            ceVar.d = bybVar.m;
        }
        ceVar.h = obj;
        ef f0 = reVar.f0();
        obj.b = f0;
        f0.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        ag7 ag7Var = this.e;
        if (ag7Var != null) {
            ag7Var.C0(bybVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
        ag7 ag7Var = this.e;
        if (ag7Var != null) {
            ag7Var.e(hf7Var, z);
        }
    }

    @Override
    public final boolean g(lf7 lf7Var) {
        return false;
    }

    @Override
    public final void h(ag7 ag7Var) {
        throw null;
    }

    @Override
    public final boolean i(lf7 lf7Var) {
        return false;
    }

    @Override
    public final void j() {
        lk6 lk6Var = this.f;
        if (lk6Var != null) {
            lk6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, hf7 hf7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = hf7Var;
        lk6 lk6Var = this.f;
        if (lk6Var != null) {
            lk6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
