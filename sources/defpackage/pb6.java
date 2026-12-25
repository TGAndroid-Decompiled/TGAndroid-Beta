package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class pb6 extends fr9 {
    public final Bitmap I;
    public final fs8 J;

    public pb6(fs8 fs8Var, Context context, hd8 hd8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, hd8Var, bitmap, null, null);
        this.J = fs8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(t31 t31Var) {
        int indexOf = t31.a.indexOf(t31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        fs8 fs8Var = this.J;
        fs8Var.X0.b(indexOf);
        fs8Var.s(t31Var);
    }
}
