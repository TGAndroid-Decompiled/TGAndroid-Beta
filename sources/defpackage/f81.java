package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class f81 extends ooc {
    public m8 a;
    public final Context b;
    public final e25 c;
    public final e d;
    public final nqa e;
    public final u81 f;

    public f81(u81 u81Var, Context context, e25 e25Var, e eVar, nqa nqaVar) {
        this.f = u81Var;
        this.b = context;
        this.c = e25Var;
        this.d = eVar;
        this.e = nqaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        u81 u81Var = this.f;
        mc9 a = u81Var.a(view);
        ArrayList arrayList = u81Var.f;
        a.setAdapter(((s81) arrayList.get(i)).c);
        if (((s81) arrayList.get(i)).b != 1 && ((s81) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new v86());
        } else {
            view.getContext();
            a.setLayoutManager(new m95(3));
        }
        a.setTag(Integer.valueOf(((s81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((s81) arrayList.get(i)).b));
        if (this.e != null) {
            ((qc9) u81Var.n).K(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        mc9 mc9Var = new mc9(context, null);
        e25 e25Var = this.c;
        if (e25Var != null) {
            e25Var.b(mc9Var);
        }
        yd3 yd3Var = (yd3) mc9Var.getItemAnimator();
        yd3Var.C = false;
        yd3Var.m = false;
        mc9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && e25Var != null) {
            mc9Var.setSections(false);
        }
        mc9Var.setCaptureSectionsDecoratorAllowed(true);
        u81 u81Var = this.f;
        if (i == 1) {
            mc9Var.setPadding(ol.M(2.0f), 0, 0, u81Var.w);
        } else {
            mc9Var.setPadding(0, 0, 0, u81Var.w);
        }
        mc9Var.setOnItemClickListener(new e81(this, mc9Var));
        mc9Var.setOnItemLongClickListener(new pe(this, mc9Var, this.d, (byte) 9));
        if (this.e == null) {
            return mc9Var;
        }
        return new t81(mc9Var, context);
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
