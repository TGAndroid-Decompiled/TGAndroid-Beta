package defpackage;

import android.content.Context;
import android.view.View;
public final class vu0 extends h3d {
    public final wu0[] a = new wu0[3];
    public final Context b;
    public final en9 c;
    public final xu0 d;

    public vu0(xu0 xu0Var, Context context, en9 en9Var) {
        this.d = xu0Var;
        this.b = context;
        this.c = en9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        wu0[] wu0VarArr = this.a;
        if (wu0VarArr[i] == null) {
            wu0VarArr[i] = new wu0(this.d, this.b, i);
        }
        return wu0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744443;
        } else if (i == 2) {
            i2 = 2131744442;
        } else {
            i2 = 2131744444;
        }
        return on6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
