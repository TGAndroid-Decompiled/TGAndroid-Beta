package defpackage;

import android.content.Context;
import android.view.View;
public final class pu0 extends lff {
    public final qu0[] a = new qu0[3];
    public final Context b;
    public final mf9 c;
    public final ru0 d;

    public pu0(ru0 ru0Var, Context context, mf9 mf9Var) {
        this.d = ru0Var;
        this.b = context;
        this.c = mf9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        qu0[] qu0VarArr = this.a;
        if (qu0VarArr[i] == null) {
            qu0VarArr[i] = new qu0(this.d, this.b, i);
        }
        return qu0VarArr[i];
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
        return ki6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
