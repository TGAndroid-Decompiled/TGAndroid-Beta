package defpackage;

import android.content.Context;
import android.view.View;
public final class f6a extends hq8 {
    public final g6a N;

    public f6a(g6a g6aVar, Context context) {
        super(2, null, context);
        this.N = g6aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        g6a g6aVar = this.N;
        if (g6aVar.getParent() instanceof View) {
            ((View) g6aVar.getParent()).invalidate();
        }
    }
}
