package defpackage;

import android.content.Context;
public final class lc6 extends m99 {
    public final oc6 p1;

    public lc6(oc6 oc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = oc6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
