package defpackage;

import android.content.Context;
public final class gi6 extends zf9 {
    public final ji6 s1;

    public gi6(ji6 ji6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = ji6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
