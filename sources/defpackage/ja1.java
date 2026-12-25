package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ja1 extends g4d {
    public o8 a;
    public final Context b;
    public final ia5 c;
    public final e d;
    public final s2b e;
    public final ya1 f;

    public ja1(ya1 ya1Var, Context context, ia5 ia5Var, e eVar, s2b s2bVar) {
        this.f = ya1Var;
        this.b = context;
        this.c = ia5Var;
        this.d = eVar;
        this.e = s2bVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        ya1 ya1Var = this.f;
        un9 a = ya1Var.a(view);
        ArrayList arrayList = ya1Var.f;
        a.setAdapter(((wa1) arrayList.get(i)).c);
        if (((wa1) arrayList.get(i)).b != 1 && ((wa1) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new bi6());
        } else {
            view.getContext();
            a.setLayoutManager(new wh5(3));
        }
        a.setTag(Integer.valueOf(((wa1) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((wa1) arrayList.get(i)).b));
        if (this.e != null) {
            ((xn9) ya1Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        un9 un9Var = new un9(context, null);
        ia5 ia5Var = this.c;
        if (ia5Var != null) {
            ia5Var.b(un9Var);
        }
        rh3 rh3Var = (rh3) un9Var.getItemAnimator();
        rh3Var.C = false;
        rh3Var.m = false;
        un9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && ia5Var != null) {
            un9Var.setSections(false);
        }
        un9Var.setCaptureSectionsDecoratorAllowed(true);
        ya1 ya1Var = this.f;
        if (i == 1) {
            un9Var.setPadding(cn.M(2.0f), 0, 0, ya1Var.w);
        } else {
            un9Var.setPadding(0, 0, 0, ya1Var.w);
        }
        un9Var.setOnItemClickListener(new ia1(this, un9Var));
        un9Var.setOnItemLongClickListener(new eg(this, un9Var, this.d, (byte) 9));
        if (this.e == null) {
            return un9Var;
        }
        return new xa1(un9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((wa1) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((wa1) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((wa1) this.f.f.get(i)).b;
    }
}
