package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class la1 extends r5d {
    public o8 a;
    public final Context b;
    public final ka5 c;
    public final e d;
    public final s3b e;
    public final ab1 f;

    public la1(ab1 ab1Var, Context context, ka5 ka5Var, e eVar, s3b s3bVar) {
        this.f = ab1Var;
        this.b = context;
        this.c = ka5Var;
        this.d = eVar;
        this.e = s3bVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        ab1 ab1Var = this.f;
        uo9 a = ab1Var.a(view);
        ArrayList arrayList = ab1Var.f;
        a.setAdapter(((ya1) arrayList.get(i)).c);
        if (((ya1) arrayList.get(i)).b != 1 && ((ya1) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new di6());
        } else {
            view.getContext();
            a.setLayoutManager(new ai5(3));
        }
        a.setTag(Integer.valueOf(((ya1) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((ya1) arrayList.get(i)).b));
        if (this.e != null) {
            ((xo9) ab1Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        uo9 uo9Var = new uo9(context, null);
        ka5 ka5Var = this.c;
        if (ka5Var != null) {
            ka5Var.b(uo9Var);
        }
        th3 th3Var = (th3) uo9Var.getItemAnimator();
        th3Var.C = false;
        th3Var.m = false;
        uo9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && ka5Var != null) {
            uo9Var.setSections(false);
        }
        uo9Var.setCaptureSectionsDecoratorAllowed(true);
        ab1 ab1Var = this.f;
        if (i == 1) {
            uo9Var.setPadding(cn.M(2.0f), 0, 0, ab1Var.w);
        } else {
            uo9Var.setPadding(0, 0, 0, ab1Var.w);
        }
        uo9Var.setOnItemClickListener(new ka1(this, uo9Var));
        uo9Var.setOnItemLongClickListener(new eg(this, uo9Var, this.d, (byte) 9));
        if (this.e == null) {
            return uo9Var;
        }
        return new za1(uo9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((ya1) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((ya1) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((ya1) this.f.f.get(i)).b;
    }
}
