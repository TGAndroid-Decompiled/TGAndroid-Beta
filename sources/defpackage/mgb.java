package defpackage;

import android.content.Context;
import android.view.View;
public final class mgb extends uf6 {
    public final ngb S;

    public mgb(ngb ngbVar, Context context, float f) {
        super(context, f);
        this.S = ngbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
