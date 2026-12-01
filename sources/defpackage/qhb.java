package defpackage;

import android.content.Context;
import android.view.View;
public final class qhb extends sg6 {
    public final rhb S;

    public qhb(rhb rhbVar, Context context, float f) {
        super(context, f);
        this.S = rhbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
