package defpackage;

import android.content.Context;
public final class d96 extends u39 {
    public final g96 p1;

    public d96(g96 g96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = g96Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
