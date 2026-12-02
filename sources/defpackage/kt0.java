package defpackage;

import android.content.Context;
import android.view.View;
public final class kt0 extends tnc {
    public final lt0[] a = new lt0[3];
    public final Context b;
    public final zb9 c;
    public final mt0 d;

    public kt0(mt0 mt0Var, Context context, zb9 zb9Var) {
        this.d = mt0Var;
        this.b = context;
        this.c = zb9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        lt0[] lt0VarArr = this.a;
        if (lt0VarArr[i] == null) {
            lt0VarArr[i] = new lt0(this.d, this.b, i);
        }
        return lt0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744563;
        } else if (i == 2) {
            i2 = 2131744562;
        } else {
            i2 = 2131744564;
        }
        return ue6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
