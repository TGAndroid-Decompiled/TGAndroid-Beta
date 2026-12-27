package defpackage;

import android.content.Context;
import android.view.View;
public final class hwb extends oq6 {
    public final iwb V;

    public hwb(iwb iwbVar, Context context, float f) {
        super(context, f);
        this.V = iwbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
