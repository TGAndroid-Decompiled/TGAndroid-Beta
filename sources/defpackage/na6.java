package defpackage;

import android.content.Context;
public final class na6 extends ft8 {
    public final za6 S;

    public na6(za6 za6Var, Context context, rxb rxbVar) {
        super(rxbVar, context, true);
        this.S = za6Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
