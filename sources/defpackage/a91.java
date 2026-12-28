package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class a91 extends lff {
    public m8 a;
    public final Context b;
    public final c65 c;
    public final e d;
    public final msa e;
    public final p91 f;

    public a91(p91 p91Var, Context context, c65 c65Var, e eVar, msa msaVar) {
        this.f = p91Var;
        this.b = context;
        this.c = c65Var;
        this.d = eVar;
        this.e = msaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        p91 p91Var = this.f;
        kf9 a = p91Var.a(view);
        ArrayList arrayList = p91Var.f;
        a.setAdapter(((n91) arrayList.get(i)).c);
        if (((n91) arrayList.get(i)).b != 1 && ((n91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new tb6());
        } else {
            view.getContext();
            a.setLayoutManager(new nd5(3));
        }
        a.setTag(Integer.valueOf(((n91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((n91) arrayList.get(i)).b));
        if (this.e != null) {
            ((mf9) p91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        kf9 kf9Var = new kf9(context, null);
        c65 c65Var = this.c;
        if (c65Var != null) {
            c65Var.b(kf9Var);
        }
        qe3 qe3Var = (qe3) kf9Var.getItemAnimator();
        qe3Var.C = false;
        qe3Var.m = false;
        kf9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && c65Var != null) {
            kf9Var.setSections(false);
        }
        kf9Var.setCaptureSectionsDecoratorAllowed(true);
        p91 p91Var = this.f;
        if (i == 1) {
            kf9Var.setPadding(nm.M(2.0f), 0, 0, p91Var.w);
        } else {
            kf9Var.setPadding(0, 0, 0, p91Var.w);
        }
        kf9Var.setOnItemClickListener(new z81(this, kf9Var));
        kf9Var.setOnItemLongClickListener(new ag(this, kf9Var, this.d, (byte) 9));
        if (this.e == null) {
            return kf9Var;
        }
        return new o91(kf9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((n91) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((n91) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((n91) this.f.f.get(i)).b;
    }
}
