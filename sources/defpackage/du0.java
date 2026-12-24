package defpackage;

import android.content.Context;
import android.view.View;
public final class du0 extends gwc {
    public final eu0[] a = new eu0[3];
    public final Context b;
    public final ei9 c;
    public final fu0 d;

    public du0(fu0 fu0Var, Context context, ei9 ei9Var) {
        this.d = fu0Var;
        this.b = context;
        this.c = ei9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        eu0[] eu0VarArr = this.a;
        if (eu0VarArr[i] == null) {
            eu0VarArr[i] = new eu0(this.d, this.b, i);
        }
        return eu0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744400;
        } else if (i == 2) {
            i2 = 2131744399;
        } else {
            i2 = 2131744401;
        }
        return wi6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
