package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class t81 extends vsc {
    public o8 a;
    public final Context b;
    public final l45 c;
    public final e d;
    public final hua e;
    public final j91 f;

    public t81(j91 j91Var, Context context, l45 l45Var, e eVar, hua huaVar) {
        this.f = j91Var;
        this.b = context;
        this.c = l45Var;
        this.d = eVar;
        this.e = huaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        j91 j91Var = this.f;
        dg9 a = j91Var.a(view);
        ArrayList arrayList = j91Var.f;
        a.setAdapter(((h91) arrayList.get(i)).c);
        if (((h91) arrayList.get(i)).b != 1 && ((h91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new nb6());
        } else {
            view.getContext();
            a.setLayoutManager(new ac5(3));
        }
        a.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        if (this.e != null) {
            ((gg9) j91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        dg9 dg9Var = new dg9(context, null);
        l45 l45Var = this.c;
        if (l45Var != null) {
            l45Var.b(dg9Var);
        }
        ve3 ve3Var = (ve3) dg9Var.getItemAnimator();
        ve3Var.C = false;
        ve3Var.m = false;
        dg9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && l45Var != null) {
            dg9Var.setSections(false);
        }
        dg9Var.setCaptureSectionsDecoratorAllowed(true);
        j91 j91Var = this.f;
        if (i == 1) {
            dg9Var.setPadding(bm.M(2.0f), 0, 0, j91Var.w);
        } else {
            dg9Var.setPadding(0, 0, 0, j91Var.w);
        }
        dg9Var.setOnItemClickListener(new s81(this, dg9Var));
        dg9Var.setOnItemLongClickListener(new cf(this, dg9Var, this.d, (byte) 9));
        if (this.e == null) {
            return dg9Var;
        }
        return new i91(dg9Var, context);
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
