package defpackage;

import android.content.Context;
import android.view.View;
public final class cu0 extends kqc {
    public final du0[] a = new du0[3];
    public final Context b;
    public final fe9 c;
    public final eu0 d;

    public cu0(eu0 eu0Var, Context context, fe9 fe9Var) {
        this.d = eu0Var;
        this.b = context;
        this.c = fe9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        du0[] du0VarArr = this.a;
        if (du0VarArr[i] == null) {
            du0VarArr[i] = new du0(this.d, this.b, i);
        }
        return du0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744518;
        } else if (i == 2) {
            i2 = 2131744517;
        } else {
            i2 = 2131744519;
        }
        return fg6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
