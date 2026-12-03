package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class g81 extends ooc {
    public m8 a;
    public final Context b;
    public final f25 c;
    public final e d;
    public final nqa e;
    public final v81 f;

    public g81(v81 v81Var, Context context, f25 f25Var, e eVar, nqa nqaVar) {
        this.f = v81Var;
        this.b = context;
        this.c = f25Var;
        this.d = eVar;
        this.e = nqaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        v81 v81Var = this.f;
        mc9 a = v81Var.a(view);
        ArrayList arrayList = v81Var.f;
        a.setAdapter(((t81) arrayList.get(i)).c);
        if (((t81) arrayList.get(i)).b != 1 && ((t81) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new w86());
        } else {
            view.getContext();
            a.setLayoutManager(new n95(3));
        }
        a.setTag(Integer.valueOf(((t81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((t81) arrayList.get(i)).b));
        if (this.e != null) {
            ((qc9) v81Var.n).K(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        mc9 mc9Var = new mc9(context, null);
        f25 f25Var = this.c;
        if (f25Var != null) {
            f25Var.b(mc9Var);
        }
        zd3 zd3Var = (zd3) mc9Var.getItemAnimator();
        zd3Var.C = false;
        zd3Var.m = false;
        mc9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && f25Var != null) {
            mc9Var.setSections(false);
        }
        mc9Var.setCaptureSectionsDecoratorAllowed(true);
        v81 v81Var = this.f;
        if (i == 1) {
            mc9Var.setPadding(pl.M(2.0f), 0, 0, v81Var.w);
        } else {
            mc9Var.setPadding(0, 0, 0, v81Var.w);
        }
        mc9Var.setOnItemClickListener(new f81(this, mc9Var));
        mc9Var.setOnItemLongClickListener(new qe(this, mc9Var, this.d, (byte) 9));
        if (this.e == null) {
            return mc9Var;
        }
        return new u81(mc9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((t81) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((t81) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((t81) this.f.f.get(i)).b;
    }
}
