package defpackage;

import android.content.Context;
import android.view.View;
public final class rhb extends rg6 {
    public final shb S;

    public rhb(shb shbVar, Context context, float f) {
        super(context, f);
        this.S = shbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
