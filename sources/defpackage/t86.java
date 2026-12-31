package defpackage;

import android.content.Context;
public final class t86 extends j39 {
    public final w86 s1;

    public t86(w86 w86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = w86Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
