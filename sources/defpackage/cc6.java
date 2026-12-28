package defpackage;

import android.content.Context;
public final class cc6 extends z69 {
    public final fc6 s1;

    public cc6(fc6 fc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = fc6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
