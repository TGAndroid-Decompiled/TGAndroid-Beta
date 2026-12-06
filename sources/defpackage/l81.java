package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class l81 extends kqc {
    public o8 a;
    public final Context b;
    public final t25 c;
    public final e d;
    public final gsa e;
    public final a91 f;

    public l81(a91 a91Var, Context context, t25 t25Var, e eVar, gsa gsaVar) {
        this.f = a91Var;
        this.b = context;
        this.c = t25Var;
        this.d = eVar;
        this.e = gsaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        a91 a91Var = this.f;
        ce9 a = a91Var.a(view);
        ArrayList arrayList = a91Var.f;
        a.setAdapter(((y81) arrayList.get(i)).c);
        if (((y81) arrayList.get(i)).b != 1 && ((y81) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new l96());
        } else {
            view.getContext();
            a.setLayoutManager(new ba5(3));
        }
        a.setTag(Integer.valueOf(((y81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((y81) arrayList.get(i)).b));
        if (this.e != null) {
            ((fe9) a91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ce9 ce9Var = new ce9(context, null);
        t25 t25Var = this.c;
        if (t25Var != null) {
            t25Var.b(ce9Var);
        }
        ee3 ee3Var = (ee3) ce9Var.getItemAnimator();
        ee3Var.C = false;
        ee3Var.m = false;
        ce9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && t25Var != null) {
            ce9Var.setSections(false);
        }
        ce9Var.setCaptureSectionsDecoratorAllowed(true);
        a91 a91Var = this.f;
        if (i == 1) {
            ce9Var.setPadding(ul.M(2.0f), 0, 0, a91Var.w);
        } else {
            ce9Var.setPadding(0, 0, 0, a91Var.w);
        }
        ce9Var.setOnItemClickListener(new k81(this, ce9Var));
        ce9Var.setOnItemLongClickListener(new we(this, ce9Var, this.d, (byte) 9));
        if (this.e == null) {
            return ce9Var;
        }
        return new z81(ce9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((y81) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((y81) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((y81) this.f.f.get(i)).b;
    }
}
