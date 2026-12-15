package defpackage;

import android.content.Context;
public final class imb extends ep5 {
    public final qmb a;

    public imb(qmb qmbVar, Context context) {
        super(context);
        this.a = qmbVar;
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
