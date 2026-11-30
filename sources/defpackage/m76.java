package defpackage;

import android.content.Context;
public final class m76 extends z19 {
    public final p76 t1;

    public m76(p76 p76Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.t1 = p76Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.t1.F = null;
    }
}
