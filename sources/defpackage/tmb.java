package defpackage;

import android.content.Context;
import android.view.View;
public final class tmb extends fk6 {
    public final umb S;

    public tmb(umb umbVar, Context context, float f) {
        super(context, f);
        this.S = umbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
