package defpackage;

import android.content.Context;
public final class i86 extends d39 {
    public final l86 p1;

    public i86(l86 l86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = l86Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
