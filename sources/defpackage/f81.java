package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class f81 extends noc {
    public m8 a;
    public final Context b;
    public final d25 c;
    public final e d;
    public final mqa e;
    public final u81 f;

    public f81(u81 u81Var, Context context, d25 d25Var, e eVar, mqa mqaVar) {
        this.f = u81Var;
        this.b = context;
        this.c = d25Var;
        this.d = eVar;
        this.e = mqaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        u81 u81Var = this.f;
        lc9 a = u81Var.a(view);
        ArrayList arrayList = u81Var.f;
        a.setAdapter(((s81) arrayList.get(i)).c);
        if (((s81) arrayList.get(i)).b != 1 && ((s81) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new u86());
        } else {
            view.getContext();
            a.setLayoutManager(new l95(3));
        }
        a.setTag(Integer.valueOf(((s81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((s81) arrayList.get(i)).b));
        if (this.e != null) {
            ((pc9) u81Var.n).K(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        lc9 lc9Var = new lc9(context, null);
        d25 d25Var = this.c;
        if (d25Var != null) {
            d25Var.b(lc9Var);
        }
        yd3 yd3Var = (yd3) lc9Var.getItemAnimator();
        yd3Var.C = false;
        yd3Var.m = false;
        lc9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && d25Var != null) {
            lc9Var.setSections(false);
        }
        lc9Var.setCaptureSectionsDecoratorAllowed(true);
        u81 u81Var = this.f;
        if (i == 1) {
            lc9Var.setPadding(ol.M(2.0f), 0, 0, u81Var.w);
        } else {
            lc9Var.setPadding(0, 0, 0, u81Var.w);
        }
        lc9Var.setOnItemClickListener(new e81(this, lc9Var));
        lc9Var.setOnItemLongClickListener(new pe(this, lc9Var, this.d, (byte) 9));
        if (this.e == null) {
            return lc9Var;
        }
        return new t81(lc9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((s81) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((s81) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((s81) this.f.f.get(i)).b;
    }
}
