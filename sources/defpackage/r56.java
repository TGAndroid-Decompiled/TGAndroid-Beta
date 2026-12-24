package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class r56 extends ml9 {
    public final Bitmap F;
    public final sm8 G;

    public r56(sm8 sm8Var, Context context, v78 v78Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, v78Var, bitmap, null, null);
        this.G = sm8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(b21 b21Var) {
        int indexOf = b21.a.indexOf(b21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        sm8 sm8Var = this.G;
        sm8Var.U0.b(indexOf);
        sm8Var.s(b21Var);
    }
}
