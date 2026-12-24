package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class q81 extends gwc {
    public o8 a;
    public final Context b;
    public final x45 c;
    public final e d;
    public final bwa e;
    public final g91 f;

    public q81(g91 g91Var, Context context, x45 x45Var, e eVar, bwa bwaVar) {
        this.f = g91Var;
        this.b = context;
        this.c = x45Var;
        this.d = eVar;
        this.e = bwaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        g91 g91Var = this.f;
        bi9 a = g91Var.a(view);
        ArrayList arrayList = g91Var.f;
        a.setAdapter(((e91) arrayList.get(i)).c);
        if (((e91) arrayList.get(i)).b != 1 && ((e91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new cc6());
        } else {
            view.getContext();
            a.setLayoutManager(new jc5(3));
        }
        a.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        if (this.e != null) {
            ((ei9) g91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        bi9 bi9Var = new bi9(context, null);
        x45 x45Var = this.c;
        if (x45Var != null) {
            x45Var.b(bi9Var);
        }
        qe3 qe3Var = (qe3) bi9Var.getItemAnimator();
        qe3Var.C = false;
        qe3Var.m = false;
        bi9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && x45Var != null) {
            bi9Var.setSections(false);
        }
        bi9Var.setCaptureSectionsDecoratorAllowed(true);
        g91 g91Var = this.f;
        if (i == 1) {
            bi9Var.setPadding(bm.M(2.0f), 0, 0, g91Var.w);
        } else {
            bi9Var.setPadding(0, 0, 0, g91Var.w);
        }
        bi9Var.setOnItemClickListener(new p81(this, bi9Var));
        bi9Var.setOnItemLongClickListener(new cf(this, bi9Var, this.d, (byte) 9));
        if (this.e == null) {
            return bi9Var;
        }
        return new f91(bi9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((e91) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((e91) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((e91) this.f.f.get(i)).b;
    }
}
