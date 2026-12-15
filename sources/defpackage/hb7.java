package defpackage;

import android.content.Context;
import android.view.View;
public final class hb7 extends vsc {
    public final Context a;
    public final cc7 b;

    public hb7(cc7 cc7Var, Context context) {
        this.b = cc7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new wb7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((zb7) this.b.e.a.get(i)).a;
    }
}
