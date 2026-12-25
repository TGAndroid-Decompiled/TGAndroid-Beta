package defpackage;

import android.content.Context;
import android.view.View;
public final class qvb extends sq6 {
    public final rvb V;

    public qvb(rvb rvbVar, Context context, float f) {
        super(context, f);
        this.V = rvbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
