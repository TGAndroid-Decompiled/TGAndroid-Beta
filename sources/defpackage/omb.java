package defpackage;

import android.content.Context;
import android.view.View;
public final class omb extends cl6 {
    public final pmb V;

    public omb(pmb pmbVar, Context context, float f) {
        super(context, f);
        this.V = pmbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
