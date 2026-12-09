package defpackage;

import android.content.Context;
import android.view.View;
public final class clb extends hj6 {
    public final dlb S;

    public clb(dlb dlbVar, Context context, float f) {
        super(context, f);
        this.S = dlbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
