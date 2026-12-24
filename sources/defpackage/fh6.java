package defpackage;

import android.content.Context;
public final class fh6 extends q19 {
    public final rh6 a0;

    public fh6(rh6 rh6Var, Context context, h8c h8cVar) {
        super(h8cVar, context, true);
        this.a0 = rh6Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
