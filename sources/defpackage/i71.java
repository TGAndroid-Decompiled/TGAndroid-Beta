package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class i71 extends mmc {
    public m8 a;
    public final Context b;
    public final n05 c;
    public final e d;
    public final poa e;
    public final x71 f;

    public i71(x71 x71Var, Context context, n05 n05Var, e eVar, poa poaVar) {
        this.f = x71Var;
        this.b = context;
        this.c = n05Var;
        this.d = eVar;
        this.e = poaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        x71 x71Var = this.f;
        ra9 a = x71Var.a(view);
        ArrayList arrayList = x71Var.f;
        a.setAdapter(((v71) arrayList.get(i)).c);
        if (((v71) arrayList.get(i)).b != 1 && ((v71) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new e76());
        } else {
            view.getContext();
            a.setLayoutManager(new u75(3));
        }
        a.setTag(Integer.valueOf(((v71) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((v71) arrayList.get(i)).b));
        if (this.e != null) {
            ((va9) x71Var.n).M(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ra9 ra9Var = new ra9(context, null);
        n05 n05Var = this.c;
        if (n05Var != null) {
            n05Var.b(ra9Var);
        }
        lc3 lc3Var = (lc3) ra9Var.getItemAnimator();
        lc3Var.C = false;
        lc3Var.m = false;
        ra9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && n05Var != null) {
            ra9Var.setSections(false);
        }
        ra9Var.setCaptureSectionsDecoratorAllowed(true);
        x71 x71Var = this.f;
        if (i == 1) {
            ra9Var.setPadding(hl.M(2.0f), 0, 0, x71Var.w);
        } else {
            ra9Var.setPadding(0, 0, 0, x71Var.w);
        }
        ra9Var.setOnItemClickListener(new h71(this, ra9Var));
        ra9Var.setOnItemLongClickListener(new ie(this, ra9Var, this.d, (byte) 9));
        if (this.e == null) {
            return ra9Var;
        }
        return new w71(ra9Var, context);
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
