package defpackage;

import android.content.Context;
import android.view.View;
public final class gkb extends ci6 {
    public final hkb S;

    public gkb(hkb hkbVar, Context context, float f) {
        super(context, f);
        this.S = hkbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
