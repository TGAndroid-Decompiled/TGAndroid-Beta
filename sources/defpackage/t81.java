package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class t81 extends nsc {
    public o8 a;
    public final Context b;
    public final j45 c;
    public final e d;
    public final eua e;
    public final j91 f;

    public t81(j91 j91Var, Context context, j45 j45Var, e eVar, eua euaVar) {
        this.f = j91Var;
        this.b = context;
        this.c = j45Var;
        this.d = eVar;
        this.e = euaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        j91 j91Var = this.f;
        ag9 a = j91Var.a(view);
        ArrayList arrayList = j91Var.f;
        a.setAdapter(((h91) arrayList.get(i)).c);
        if (((h91) arrayList.get(i)).b != 1 && ((h91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new lb6());
        } else {
            view.getContext();
            a.setLayoutManager(new yb5(3));
        }
        a.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        if (this.e != null) {
            ((dg9) j91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ag9 ag9Var = new ag9(context, null);
        j45 j45Var = this.c;
        if (j45Var != null) {
            j45Var.b(ag9Var);
        }
        ve3 ve3Var = (ve3) ag9Var.getItemAnimator();
        ve3Var.C = false;
        ve3Var.m = false;
        ag9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && j45Var != null) {
            ag9Var.setSections(false);
        }
        ag9Var.setCaptureSectionsDecoratorAllowed(true);
        j91 j91Var = this.f;
        if (i == 1) {
            ag9Var.setPadding(bm.M(2.0f), 0, 0, j91Var.w);
        } else {
            ag9Var.setPadding(0, 0, 0, j91Var.w);
        }
        ag9Var.setOnItemClickListener(new s81(this, ag9Var));
        ag9Var.setOnItemLongClickListener(new cf(this, ag9Var, this.d, (byte) 9));
        if (this.e == null) {
            return ag9Var;
        }
        return new i91(ag9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((h91) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((h91) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((h91) this.f.f.get(i)).b;
    }
}
