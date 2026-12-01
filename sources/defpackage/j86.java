package defpackage;

import android.content.Context;
public final class j86 extends c39 {
    public final m86 p1;

    public j86(m86 m86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = m86Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
