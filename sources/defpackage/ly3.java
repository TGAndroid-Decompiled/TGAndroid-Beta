package defpackage;

import android.content.Context;
import android.view.View;
public final class ly3 extends erc {
    public final boolean a;
    public final Context b;
    public final mz3 c;

    public ly3(mz3 mz3Var, boolean z, Context context) {
        this.c = mz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        wy3 wy3Var = (wy3) view;
        if (this.a) {
            i = 1;
        }
        wy3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        mz3 mz3Var = this.c;
        if (i == 1) {
            return new vy3(mz3Var, context);
        }
        return new bz3(mz3Var, context);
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
