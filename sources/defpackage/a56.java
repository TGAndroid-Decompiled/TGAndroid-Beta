package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class a56 extends lj9 {
    public final Bitmap F;
    public final vk8 G;

    public a56(vk8 vk8Var, Context context, y58 y58Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, y58Var, bitmap, null, null);
        this.G = vk8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        vk8 vk8Var = this.G;
        vk8Var.U0.b(indexOf);
        vk8Var.s(e21Var);
    }
}
