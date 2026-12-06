package defpackage;

import android.content.Context;
public final class t96 extends m59 {
    public final w96 p1;

    public t96(w96 w96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = w96Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
