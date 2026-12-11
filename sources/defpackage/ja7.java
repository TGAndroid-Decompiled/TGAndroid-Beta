package defpackage;

import android.content.Context;
import android.view.View;
public final class ja7 extends uqc {
    public final Context a;
    public final eb7 b;

    public ja7(eb7 eb7Var, Context context) {
        this.b = eb7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new ya7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((bb7) this.b.e.a.get(i)).a;
    }
}
