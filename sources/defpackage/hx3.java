package defpackage;

import android.content.Context;
import android.view.View;
public final class hx3 extends mnc {
    public final boolean a;
    public final Context b;
    public final iy3 c;

    public hx3(iy3 iy3Var, boolean z, Context context) {
        this.c = iy3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        sx3 sx3Var = (sx3) view;
        if (this.a) {
            i = 1;
        }
        sx3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        iy3 iy3Var = this.c;
        if (i == 1) {
            return new rx3(iy3Var, context);
        }
        return new xx3(iy3Var, context);
    }

    @Override
    public final int e() {
        if (this.a) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int h(int i) {
        if (i != 0 && i != 1) {
            return 1;
        }
        return 0;
    }
}
