package defpackage;

import android.content.Context;
public final class ob3 implements f55 {
    public final pb3 a;
    public final xn2 b;

    public ob3(pb3 pb3Var, xn2 xn2Var) {
        this.a = pb3Var;
        this.b = xn2Var;
    }

    @Override
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override
    public final m55 f(Context context, boolean z) {
        return new qb3(context, this.a, this.b);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
