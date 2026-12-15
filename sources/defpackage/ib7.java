package defpackage;

import android.content.Context;
import android.view.View;
public final class ib7 extends xsc {
    public final Context a;
    public final dc7 b;

    public ib7(dc7 dc7Var, Context context) {
        this.b = dc7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new xb7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((ac7) this.b.e.a.get(i)).a;
    }
}
