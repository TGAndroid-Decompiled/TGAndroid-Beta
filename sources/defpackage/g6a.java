package defpackage;

import android.content.Context;
import android.view.View;
public final class g6a extends iq8 {
    public final h6a N;

    public g6a(h6a h6aVar, Context context) {
        super(2, null, context);
        this.N = h6aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        h6a h6aVar = this.N;
        if (h6aVar.getParent() instanceof View) {
            ((View) h6aVar.getParent()).invalidate();
        }
    }
}
