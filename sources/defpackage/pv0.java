package defpackage;

import android.content.Context;
import android.view.View;
public final class pv0 extends xoe {
    public final qv0[] a = new qv0[3];
    public final Context b;
    public final ro9 c;
    public final rv0 d;

    public pv0(rv0 rv0Var, Context context, ro9 ro9Var) {
        this.d = rv0Var;
        this.b = context;
        this.c = ro9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        qv0[] qv0VarArr = this.a;
        if (qv0VarArr[i] == null) {
            qv0VarArr[i] = new qv0(this.d, this.b, i);
        }
        return qv0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744372;
        } else if (i == 2) {
            i2 = 2131744371;
        } else {
            i2 = 2131744373;
        }
        return qo6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
