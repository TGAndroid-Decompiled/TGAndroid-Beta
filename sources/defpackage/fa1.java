package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class fa1 extends xoe {
    public o8 a;
    public final Context b;
    public final ea5 c;
    public final e d;
    public final k3b e;
    public final ua1 f;

    public fa1(ua1 ua1Var, Context context, ea5 ea5Var, e eVar, k3b k3bVar) {
        this.f = ua1Var;
        this.b = context;
        this.c = ea5Var;
        this.d = eVar;
        this.e = k3bVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        ua1 ua1Var = this.f;
        oo9 a = ua1Var.a(view);
        ArrayList arrayList = ua1Var.f;
        a.setAdapter(((sa1) arrayList.get(i)).c);
        if (((sa1) arrayList.get(i)).b != 1 && ((sa1) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new xh6());
        } else {
            view.getContext();
            a.setLayoutManager(new rh5(3));
        }
        a.setTag(Integer.valueOf(((sa1) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((sa1) arrayList.get(i)).b));
        if (this.e != null) {
            ((ro9) ua1Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        oo9 oo9Var = new oo9(context, null);
        ea5 ea5Var = this.c;
        if (ea5Var != null) {
            ea5Var.b(oo9Var);
        }
        lh3 lh3Var = (lh3) oo9Var.getItemAnimator();
        lh3Var.C = false;
        lh3Var.m = false;
        oo9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && ea5Var != null) {
            oo9Var.setSections(false);
        }
        oo9Var.setCaptureSectionsDecoratorAllowed(true);
        ua1 ua1Var = this.f;
        if (i == 1) {
            oo9Var.setPadding(an.M(2.0f), 0, 0, ua1Var.w);
        } else {
            oo9Var.setPadding(0, 0, 0, ua1Var.w);
        }
        oo9Var.setOnItemClickListener(new ea1(this, oo9Var));
        oo9Var.setOnItemLongClickListener(new dg(this, oo9Var, this.d, (byte) 9));
        if (this.e == null) {
            return oo9Var;
        }
        return new ta1(oo9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((sa1) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((sa1) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((sa1) this.f.f.get(i)).b;
    }
}
