package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class t71 extends tnc {
    public m8 a;
    public final Context b;
    public final j15 c;
    public final e d;
    public final xpa e;
    public final i81 f;

    public t71(i81 i81Var, Context context, j15 j15Var, e eVar, xpa xpaVar) {
        this.f = i81Var;
        this.b = context;
        this.c = j15Var;
        this.d = eVar;
        this.e = xpaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        i81 i81Var = this.f;
        ub9 a = i81Var.a(view);
        ArrayList arrayList = i81Var.f;
        a.setAdapter(((g81) arrayList.get(i)).c);
        if (((g81) arrayList.get(i)).b != 1 && ((g81) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new a86());
        } else {
            view.getContext();
            a.setLayoutManager(new r85(3));
        }
        a.setTag(Integer.valueOf(((g81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((g81) arrayList.get(i)).b));
        if (this.e != null) {
            ((zb9) i81Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ub9 ub9Var = new ub9(context, null);
        j15 j15Var = this.c;
        if (j15Var != null) {
            j15Var.b(ub9Var);
        }
        fd3 fd3Var = (fd3) ub9Var.getItemAnimator();
        fd3Var.C = false;
        fd3Var.m = false;
        ub9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && j15Var != null) {
            ub9Var.setSections(false);
        }
        ub9Var.setCaptureSectionsDecoratorAllowed(true);
        i81 i81Var = this.f;
        if (i == 1) {
            ub9Var.setPadding(gl.M(2.0f), 0, 0, i81Var.w);
        } else {
            ub9Var.setPadding(0, 0, 0, i81Var.w);
        }
        ub9Var.setOnItemClickListener(new s71(this, ub9Var));
        ub9Var.setOnItemLongClickListener(new he(this, ub9Var, this.d, (byte) 9));
        if (this.e == null) {
            return ub9Var;
        }
        return new h81(ub9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((g81) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((g81) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((g81) this.f.f.get(i)).b;
    }
}
