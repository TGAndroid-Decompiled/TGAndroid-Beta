package defpackage;

import android.content.Context;
import android.view.View;
public final class ci7 extends xoe {
    public final Context a;
    public final xi7 b;

    public ci7(xi7 xi7Var, Context context) {
        this.b = xi7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new ri7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((ui7) this.b.e.a.get(i)).a;
    }
}
