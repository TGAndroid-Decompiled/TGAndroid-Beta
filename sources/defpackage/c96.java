package defpackage;

import android.content.Context;
public final class c96 extends t39 {
    public final f96 p1;

    public c96(f96 f96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = f96Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
