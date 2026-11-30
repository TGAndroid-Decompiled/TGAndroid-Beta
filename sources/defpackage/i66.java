package defpackage;

import android.content.Context;
public final class i66 extends r09 {
    public final l66 t1;

    public i66(l66 l66Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.t1 = l66Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.t1.F = null;
    }
}
