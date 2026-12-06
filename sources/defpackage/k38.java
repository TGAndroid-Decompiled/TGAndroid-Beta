package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class k38 extends ph9 {
    public final oib F;

    public k38(oib oibVar, Context context, a48 a48Var, Bitmap bitmap, Bitmap bitmap2, wm0 wm0Var) {
        super(context, a48Var, bitmap, bitmap2, wm0Var);
        this.F = oibVar;
    }

    @Override
    public final void g(z11 z11Var) {
        int indexOf = z11.a.indexOf(z11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        oib oibVar = this.F;
        oibVar.K0.b(indexOf);
        oibVar.s(z11Var);
    }
}
