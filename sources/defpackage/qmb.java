package defpackage;

import android.content.Context;
import android.view.View;
public final class qmb extends ek6 {
    public final rmb S;

    public qmb(rmb rmbVar, Context context, float f) {
        super(context, f);
        this.S = rmbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
