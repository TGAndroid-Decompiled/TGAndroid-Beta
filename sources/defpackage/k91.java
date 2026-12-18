package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class k91 extends h3d {
    public o8 a;
    public final Context b;
    public final b95 c;
    public final e d;
    public final e2b e;
    public final aa1 f;

    public k91(aa1 aa1Var, Context context, b95 b95Var, e eVar, e2b e2bVar) {
        this.f = aa1Var;
        this.b = context;
        this.c = b95Var;
        this.d = eVar;
        this.e = e2bVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        aa1 aa1Var = this.f;
        bn9 a = aa1Var.a(view);
        ArrayList arrayList = aa1Var.f;
        a.setAdapter(((y91) arrayList.get(i)).c);
        if (((y91) arrayList.get(i)).b != 1 && ((y91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new ug6());
        } else {
            view.getContext();
            a.setLayoutManager(new tg5(3));
        }
        a.setTag(Integer.valueOf(((y91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((y91) arrayList.get(i)).b));
        if (this.e != null) {
            ((en9) aa1Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        bn9 bn9Var = new bn9(context, null);
        b95 b95Var = this.c;
        if (b95Var != null) {
            b95Var.b(bn9Var);
        }
        pg3 pg3Var = (pg3) bn9Var.getItemAnimator();
        pg3Var.C = false;
        pg3Var.m = false;
        bn9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && b95Var != null) {
            bn9Var.setSections(false);
        }
        bn9Var.setCaptureSectionsDecoratorAllowed(true);
        aa1 aa1Var = this.f;
        if (i == 1) {
            bn9Var.setPadding(cm.M(2.0f), 0, 0, aa1Var.w);
        } else {
            bn9Var.setPadding(0, 0, 0, aa1Var.w);
        }
        bn9Var.setOnItemClickListener(new j91(this, bn9Var));
        bn9Var.setOnItemLongClickListener(new df(this, bn9Var, this.d, (byte) 9));
        if (this.e == null) {
            return bn9Var;
        }
        return new z91(bn9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((y91) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((y91) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((y91) this.f.f.get(i)).b;
    }
}
