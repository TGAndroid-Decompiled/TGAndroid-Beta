package defpackage;

import android.content.Context;
public final class o96 extends d59 {
    public final r96 p1;

    public o96(r96 r96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = r96Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
