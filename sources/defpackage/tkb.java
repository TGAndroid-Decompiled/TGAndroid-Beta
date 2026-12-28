package defpackage;

import android.content.Context;
import android.view.View;
public final class tkb extends hk6 {
    public final ukb V;

    public tkb(ukb ukbVar, Context context, float f) {
        super(context, f);
        this.V = ukbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
