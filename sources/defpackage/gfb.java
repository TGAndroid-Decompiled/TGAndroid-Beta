package defpackage;

import android.content.Context;
import android.view.View;
public final class gfb extends lh6 {
    public final ffb V;

    public gfb(ffb ffbVar, Context context, float f) {
        super(context, f);
        this.V = ffbVar;
    }

    @Override
    public final void invalidate() {
        View view = (View) this.V.e;
        if (view != null) {
            view.invalidate();
        }
    }
}
