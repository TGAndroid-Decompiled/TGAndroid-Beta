package defpackage;

import android.content.Context;
public final class pa6 extends it8 {
    public final bb6 S;

    public pa6(bb6 bb6Var, Context context, yxb yxbVar) {
        super(yxbVar, context, true);
        this.S = bb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
