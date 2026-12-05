package defpackage;

import android.content.Context;
public final class i86 extends dr8 {
    public final u86 S;

    public i86(u86 u86Var, Context context, hvb hvbVar) {
        super(hvbVar, context, true);
        this.S = u86Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
