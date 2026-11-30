package defpackage;

import android.content.Context;
import android.view.View;
public final class ffb extends pe6 {
    public final gfb S;

    public ffb(gfb gfbVar, Context context, float f) {
        super(context, f);
        this.S = gfbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
