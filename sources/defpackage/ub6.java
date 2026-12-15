package defpackage;

import android.content.Context;
public final class ub6 extends l79 {
    public final xb6 p1;

    public ub6(xb6 xb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = xb6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
