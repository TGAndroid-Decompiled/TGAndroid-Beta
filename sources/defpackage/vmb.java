package defpackage;

import android.content.Context;
import android.view.View;
public final class vmb extends hk6 {
    public final wmb S;

    public vmb(wmb wmbVar, Context context, float f) {
        super(context, f);
        this.S = wmbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
