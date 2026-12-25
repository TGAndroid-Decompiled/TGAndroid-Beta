package defpackage;

import android.content.Context;
import android.view.View;
public final class tv0 extends g4d {
    public final uv0[] a = new uv0[3];
    public final Context b;
    public final xn9 c;
    public final vv0 d;

    public tv0(vv0 vv0Var, Context context, xn9 xn9Var) {
        this.d = vv0Var;
        this.b = context;
        this.c = xn9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        uv0[] uv0VarArr = this.a;
        if (uv0VarArr[i] == null) {
            uv0VarArr[i] = new uv0(this.d, this.b, i);
        }
        return uv0VarArr[i];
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
        return uo6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
