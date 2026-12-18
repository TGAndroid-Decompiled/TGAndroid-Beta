package defpackage;

import android.content.Context;
import android.view.View;
public final class nub extends mp6 {
    public final oub V;

    public nub(oub oubVar, Context context, float f) {
        super(context, f);
        this.V = oubVar;
    }

    @Override
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
