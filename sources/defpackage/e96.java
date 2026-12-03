package defpackage;

import android.content.Context;
public final class e96 extends u39 {
    public final h96 p1;

    public e96(h96 h96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = h96Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
