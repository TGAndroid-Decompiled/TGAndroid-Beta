package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class kb6 extends zr9 {
    public final Bitmap I;
    public final bt8 J;

    public kb6(bt8 bt8Var, Context context, ce8 ce8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, ce8Var, bitmap, null, null);
        this.J = bt8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(p31 p31Var) {
        int indexOf = p31.a.indexOf(p31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        bt8 bt8Var = this.J;
        bt8Var.X0.b(indexOf);
        bt8Var.s(p31Var);
    }
}
