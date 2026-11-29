package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class h81 extends plc {
    public m8 a;
    public final Context b;
    public final o05 c;
    public final e d;
    public final rna e;
    public final x81 f;

    public h81(x81 x81Var, Context context, o05 o05Var, e eVar, rna rnaVar) {
        this.f = x81Var;
        this.b = context;
        this.c = o05Var;
        this.d = eVar;
        this.e = rnaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        x81 x81Var = this.f;
        u99 a = x81Var.a(view);
        ArrayList arrayList = x81Var.f;
        a.setAdapter(((v81) arrayList.get(i)).c);
        if (((v81) arrayList.get(i)).b != 1 && ((v81) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new v66());
        } else {
            view.getContext();
            a.setLayoutManager(new m75(3));
        }
        a.setTag(Integer.valueOf(((v81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((v81) arrayList.get(i)).b));
        if (this.e != null) {
            ((y99) x81Var.n).M(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        u99 u99Var = new u99(context, null);
        o05 o05Var = this.c;
        if (o05Var != null) {
            o05Var.b(u99Var);
        }
        hd3 hd3Var = (hd3) u99Var.getItemAnimator();
        hd3Var.C = false;
        hd3Var.m = false;
        u99Var.setClipToPadding(false);
        if (i != 1 && i != 4 && o05Var != null) {
            u99Var.setSections(false);
        }
        u99Var.setCaptureSectionsDecoratorAllowed(true);
        x81 x81Var = this.f;
        if (i == 1) {
            u99Var.setPadding(hm.L(2.0f), 0, 0, x81Var.w);
        } else {
            u99Var.setPadding(0, 0, 0, x81Var.w);
        }
        u99Var.setOnItemClickListener(new g81(this, u99Var));
        u99Var.setOnItemLongClickListener(new jf(this, u99Var, this.d, (byte) 9));
        if (this.e == null) {
            return u99Var;
        }
        return new w81(u99Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((v81) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((v81) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((v81) this.f.f.get(i)).b;
    }
}
