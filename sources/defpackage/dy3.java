package defpackage;

import android.content.Context;
import android.view.View;
public final class dy3 extends dqc {
    public final boolean a;
    public final Context b;
    public final ez3 c;

    public dy3(ez3 ez3Var, boolean z, Context context) {
        this.c = ez3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        oy3 oy3Var = (oy3) view;
        if (this.a) {
            i = 1;
        }
        oy3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ez3 ez3Var = this.c;
        if (i == 1) {
            return new ny3(ez3Var, context);
        }
        return new ty3(ez3Var, context);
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
