package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class i71 extends elc {
    public m8 a;
    public final Context b;
    public final sz4 c;
    public final e d;
    public final ina e;
    public final x71 f;

    public i71(x71 x71Var, Context context, sz4 sz4Var, e eVar, ina inaVar) {
        this.f = x71Var;
        this.b = context;
        this.c = sz4Var;
        this.d = eVar;
        this.e = inaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        x71 x71Var = this.f;
        l99 a = x71Var.a(view);
        ArrayList arrayList = x71Var.f;
        a.setAdapter(((v71) arrayList.get(i)).c);
        if (((v71) arrayList.get(i)).b != 1 && ((v71) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new a66());
        } else {
            view.getContext();
            a.setLayoutManager(new r65(3));
        }
        a.setTag(Integer.valueOf(((v71) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((v71) arrayList.get(i)).b));
        if (this.e != null) {
            ((p99) x71Var.n).M(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        l99 l99Var = new l99(context, null);
        sz4 sz4Var = this.c;
        if (sz4Var != null) {
            sz4Var.b(l99Var);
        }
        ic3 ic3Var = (ic3) l99Var.getItemAnimator();
        ic3Var.C = false;
        ic3Var.m = false;
        l99Var.setClipToPadding(false);
        if (i != 1 && i != 4 && sz4Var != null) {
            l99Var.setSections(false);
        }
        l99Var.setCaptureSectionsDecoratorAllowed(true);
        x71 x71Var = this.f;
        if (i == 1) {
            l99Var.setPadding(gl.M(2.0f), 0, 0, x71Var.w);
        } else {
            l99Var.setPadding(0, 0, 0, x71Var.w);
        }
        l99Var.setOnItemClickListener(new h71(this, l99Var));
        l99Var.setOnItemLongClickListener(new he(this, l99Var, this.d, (byte) 9));
        if (this.e == null) {
            return l99Var;
        }
        return new w71(l99Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((v71) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((v71) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((v71) this.f.f.get(i)).b;
    }
}
