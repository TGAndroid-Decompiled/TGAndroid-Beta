package defpackage;

import android.content.Context;
public final class d76 extends ep8 {
    public final p76 S;

    public d76(p76 p76Var, Context context, ysb ysbVar) {
        super(ysbVar, context, true);
        this.S = p76Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
