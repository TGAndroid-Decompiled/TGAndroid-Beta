package defpackage;

import android.content.Context;
import android.view.View;
public final class h87 extends tnc {
    public final Context a;
    public final b97 b;

    public h87(b97 b97Var, Context context) {
        this.b = b97Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new v87(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((y87) this.b.e.a.get(i)).a;
    }
}
