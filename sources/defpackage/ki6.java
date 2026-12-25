package defpackage;

import android.content.Context;
public final class ki6 extends df9 {
    public final ni6 s1;

    public ki6(ni6 ni6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = ni6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
