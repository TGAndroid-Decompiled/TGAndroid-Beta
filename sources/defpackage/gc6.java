package defpackage;

import android.content.Context;
public final class gc6 extends s89 {
    public final jc6 s1;

    public gc6(jc6 jc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = jc6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
