package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class d56 extends pj9 {
    public final Bitmap F;
    public final zk8 G;

    public d56(zk8 zk8Var, Context context, c68 c68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, c68Var, bitmap, null, null);
        this.G = zk8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        zk8 zk8Var = this.G;
        zk8Var.U0.b(indexOf);
        zk8Var.s(e21Var);
    }
}
