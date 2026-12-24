package defpackage;

import android.content.Context;
public final class iob extends rp5 {
    public final qob a;

    public iob(qob qobVar, Context context) {
        super(context);
        this.a = qobVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
