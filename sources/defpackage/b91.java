package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class b91 extends ijf {
    public m8 a;
    public final Context b;
    public final d65 c;
    public final e d;
    public final fua e;
    public final q91 f;

    public b91(q91 q91Var, Context context, d65 d65Var, e eVar, fua fuaVar) {
        this.f = q91Var;
        this.b = context;
        this.c = d65Var;
        this.d = eVar;
        this.e = fuaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        q91 q91Var = this.f;
        ch9 a = q91Var.a(view);
        ArrayList arrayList = q91Var.f;
        a.setAdapter(((o91) arrayList.get(i)).c);
        if (((o91) arrayList.get(i)).b != 1 && ((o91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new xb6());
        } else {
            view.getContext();
            a.setLayoutManager(new pd5(3));
        }
        a.setTag(Integer.valueOf(((o91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((o91) arrayList.get(i)).b));
        if (this.e != null) {
            ((eh9) q91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ch9 ch9Var = new ch9(context, null);
        d65 d65Var = this.c;
        if (d65Var != null) {
            d65Var.b(ch9Var);
        }
        re3 re3Var = (re3) ch9Var.getItemAnimator();
        re3Var.C = false;
        re3Var.m = false;
        ch9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && d65Var != null) {
            ch9Var.setSections(false);
        }
        ch9Var.setCaptureSectionsDecoratorAllowed(true);
        q91 q91Var = this.f;
        if (i == 1) {
            ch9Var.setPadding(nm.M(2.0f), 0, 0, q91Var.w);
        } else {
            ch9Var.setPadding(0, 0, 0, q91Var.w);
        }
        ch9Var.setOnItemClickListener(new a91(this, ch9Var));
        ch9Var.setOnItemLongClickListener(new ag(this, ch9Var, this.d, (byte) 9));
        if (this.e == null) {
            return ch9Var;
        }
        return new p91(ch9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((o91) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((o91) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((o91) this.f.f.get(i)).b;
    }
}
