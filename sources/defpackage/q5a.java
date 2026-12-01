package defpackage;

import android.content.Context;
import android.view.View;
public final class q5a extends tp8 {
    public final r5a N;

    public q5a(r5a r5aVar, Context context) {
        super(2, null, context);
        this.N = r5aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        r5a r5aVar = this.N;
        if (r5aVar.getParent() instanceof View) {
            ((View) r5aVar.getParent()).invalidate();
        }
    }
}
