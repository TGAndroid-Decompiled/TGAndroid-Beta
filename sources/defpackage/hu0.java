package defpackage;

import android.content.Context;
import android.view.View;
public final class hu0 extends xsc {
    public final iu0[] a = new iu0[3];
    public final Context b;
    public final hg9 c;
    public final ju0 d;

    public hu0(ju0 ju0Var, Context context, hg9 hg9Var) {
        this.d = ju0Var;
        this.b = context;
        this.c = hg9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        iu0[] iu0VarArr = this.a;
        if (iu0VarArr[i] == null) {
            iu0VarArr[i] = new iu0(this.d, this.b, i);
        }
        return iu0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744479;
        } else if (i == 2) {
            i2 = 2131744478;
        } else {
            i2 = 2131744480;
        }
        return ii6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
