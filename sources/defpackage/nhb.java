package defpackage;

import android.content.Context;
import android.view.View;
public final class nhb extends rg6 {
    public final ohb S;

    public nhb(ohb ohbVar, Context context, float f) {
        super(context, f);
        this.S = ohbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
