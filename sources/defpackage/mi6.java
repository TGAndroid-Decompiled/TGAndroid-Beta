package defpackage;

import android.content.Context;
public final class mi6 extends cg9 {
    public final pi6 s1;

    public mi6(pi6 pi6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = pi6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
