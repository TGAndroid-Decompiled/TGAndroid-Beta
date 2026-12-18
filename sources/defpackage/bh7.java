package defpackage;

import android.content.Context;
import android.view.View;
public final class bh7 extends h3d {
    public final Context a;
    public final vh7 b;

    public bh7(vh7 vh7Var, Context context) {
        this.b = vh7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new ph7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((sh7) this.b.e.a.get(i)).a;
    }
}
