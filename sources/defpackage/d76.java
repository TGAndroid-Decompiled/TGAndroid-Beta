package defpackage;

import android.content.Context;
public final class d76 extends z09 {
    public final g76 t1;

    public d76(g76 g76Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.t1 = g76Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.t1.F = null;
    }
}
