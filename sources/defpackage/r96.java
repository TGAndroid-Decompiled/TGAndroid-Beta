package defpackage;

import android.content.Context;
public final class r96 extends fs8 {
    public final da6 S;

    public r96(da6 da6Var, Context context, ewb ewbVar) {
        super(ewbVar, context, true);
        this.S = da6Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
