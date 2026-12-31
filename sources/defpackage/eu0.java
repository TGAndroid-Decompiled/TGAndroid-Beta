package defpackage;

import android.content.Context;
import android.view.View;
public final class eu0 extends mrf {
    public final fu0[] a = new fu0[3];
    public final Context b;
    public final tb9 c;
    public final gu0 d;

    public eu0(gu0 gu0Var, Context context, tb9 tb9Var) {
        this.d = gu0Var;
        this.b = context;
        this.c = tb9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override
    public final View d(int i) {
        fu0[] fu0VarArr = this.a;
        if (fu0VarArr[i] == null) {
            fu0VarArr[i] = new fu0(this.d, this.b, i);
        }
        return fu0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744337;
        } else if (i == 2) {
            i2 = 2131744336;
        } else {
            i2 = 2131744338;
        }
        return rf6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
