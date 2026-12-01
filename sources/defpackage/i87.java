package defpackage;

import android.content.Context;
import android.view.View;
public final class i87 extends pnc {
    public final Context a;
    public final c97 b;

    public i87(c97 c97Var, Context context) {
        this.b = c97Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new w87(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((z87) this.b.e.a.get(i)).a;
    }
}
