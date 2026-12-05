package defpackage;

import android.content.Context;
import android.view.View;
public final class m97 extends dqc {
    public final Context a;
    public final ga7 b;

    public m97(ga7 ga7Var, Context context) {
        this.b = ga7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new aa7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((da7) this.b.e.a.get(i)).a;
    }
}
