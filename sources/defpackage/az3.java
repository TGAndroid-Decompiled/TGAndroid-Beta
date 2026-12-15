package defpackage;

import android.content.Context;
import android.view.View;
public final class az3 extends xsc {
    public final boolean a;
    public final Context b;
    public final b04 c;

    public az3(b04 b04Var, boolean z, Context context) {
        this.c = b04Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        lz3 lz3Var = (lz3) view;
        if (this.a) {
            i = 1;
        }
        lz3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        b04 b04Var = this.c;
        if (i == 1) {
            return new kz3(b04Var, context);
        }
        return new qz3(b04Var, context);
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
