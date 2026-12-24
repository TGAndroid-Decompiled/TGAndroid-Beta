package defpackage;

import android.content.Context;
import android.view.View;
public final class uv0 extends r5d {
    public final vv0[] a = new vv0[3];
    public final Context b;
    public final xo9 c;
    public final wv0 d;

    public uv0(wv0 wv0Var, Context context, xo9 xo9Var) {
        this.d = wv0Var;
        this.b = context;
        this.c = xo9Var;
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override
    public final View d(int i) {
        vv0[] vv0VarArr = this.a;
        if (vv0VarArr[i] == null) {
            vv0VarArr[i] = new vv0(this.d, this.b, i);
        }
        return vv0VarArr[i];
    }

    @Override
    public final int e() {
        return this.a.length;
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        if (i == 1) {
            i2 = 2131744369;
        } else if (i == 2) {
            i2 = 2131744368;
        } else {
            i2 = 2131744370;
        }
        return xo6.M0(i2, null);
    }

    @Override
    public final int h(int i) {
        return i;
    }
}
