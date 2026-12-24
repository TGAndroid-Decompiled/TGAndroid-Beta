package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class g78 extends ml9 {
    public final bnb F;

    public g78(bnb bnbVar, Context context, v78 v78Var, Bitmap bitmap, Bitmap bitmap2, an0 an0Var) {
        super(context, v78Var, bitmap, bitmap2, an0Var);
        this.F = bnbVar;
    }

    @Override
    public final void g(b21 b21Var) {
        int indexOf = b21.a.indexOf(b21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        bnb bnbVar = this.F;
        bnbVar.L0.b(indexOf);
        bnbVar.s(b21Var);
    }
}
