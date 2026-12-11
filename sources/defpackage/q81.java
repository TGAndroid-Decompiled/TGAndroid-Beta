package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class q81 extends uqc {
    public o8 a;
    public final Context b;
    public final y35 c;
    public final e d;
    public final vsa e;
    public final g91 f;

    public q81(g91 g91Var, Context context, y35 y35Var, e eVar, vsa vsaVar) {
        this.f = g91Var;
        this.b = context;
        this.c = y35Var;
        this.d = eVar;
        this.e = vsaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        g91 g91Var = this.f;
        ye9 a = g91Var.a(view);
        ArrayList arrayList = g91Var.f;
        a.setAdapter(((e91) arrayList.get(i)).c);
        if (((e91) arrayList.get(i)).b != 1 && ((e91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new pa6());
        } else {
            view.getContext();
            a.setLayoutManager(new gb5(3));
        }
        a.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        if (this.e != null) {
            ((bf9) g91Var.n).K(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ye9 ye9Var = new ye9(context, null);
        y35 y35Var = this.c;
        if (y35Var != null) {
            y35Var.b(ye9Var);
        }
        he3 he3Var = (he3) ye9Var.getItemAnimator();
        he3Var.C = false;
        he3Var.m = false;
        ye9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && y35Var != null) {
            ye9Var.setSections(false);
        }
        ye9Var.setCaptureSectionsDecoratorAllowed(true);
        g91 g91Var = this.f;
        if (i == 1) {
            ye9Var.setPadding(am.M(2.0f), 0, 0, g91Var.w);
        } else {
            ye9Var.setPadding(0, 0, 0, g91Var.w);
        }
        ye9Var.setOnItemClickListener(new p81(this, ye9Var));
        ye9Var.setOnItemLongClickListener(new bf(this, ye9Var, this.d, (byte) 9));
        if (this.e == null) {
            return ye9Var;
        }
        return new f91(ye9Var, context);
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
