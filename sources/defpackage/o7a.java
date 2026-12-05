package defpackage;

import android.content.Context;
import android.view.View;
public final class o7a extends rr8 {
    public final p7a N;

    public o7a(p7a p7aVar, Context context) {
        super(2, null, context);
        this.N = p7aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        p7a p7aVar = this.N;
        if (p7aVar.getParent() instanceof View) {
            ((View) p7aVar.getParent()).invalidate();
        }
    }
}
