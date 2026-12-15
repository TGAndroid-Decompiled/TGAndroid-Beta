package defpackage;

import android.content.Context;
import android.view.View;
public final class q9a extends tt8 {
    public final r9a N;

    public q9a(r9a r9aVar, Context context) {
        super(2, null, context);
        this.N = r9aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        r9a r9aVar = this.N;
        if (r9aVar.getParent() instanceof View) {
            ((View) r9aVar.getParent()).invalidate();
        }
    }
}
