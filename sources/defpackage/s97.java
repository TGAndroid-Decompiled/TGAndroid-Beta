package defpackage;

import android.content.Context;
import android.view.View;
public final class s97 extends kqc {
    public final Context a;
    public final ma7 b;

    public s97(ma7 ma7Var, Context context) {
        this.b = ma7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new ga7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((ja7) this.b.e.a.get(i)).a;
    }
}
