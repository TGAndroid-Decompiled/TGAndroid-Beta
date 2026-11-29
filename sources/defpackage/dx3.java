package defpackage;

import android.content.Context;
import android.view.View;
public final class dx3 extends plc {
    public final boolean a;
    public final Context b;
    public final fy3 c;

    public dx3(fy3 fy3Var, boolean z, Context context) {
        this.c = fy3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        px3 px3Var = (px3) view;
        if (this.a) {
            i = 1;
        }
        px3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        fy3 fy3Var = this.c;
        if (i == 1) {
            return new ox3(fy3Var, context);
        }
        return new ux3(fy3Var, context);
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
