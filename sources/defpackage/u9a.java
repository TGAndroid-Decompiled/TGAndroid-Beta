package defpackage;

import android.content.Context;
import android.view.View;
public final class u9a extends xt8 {
    public final v9a N;

    public u9a(v9a v9aVar, Context context) {
        super(2, null, context);
        this.N = v9aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        v9a v9aVar = this.N;
        if (v9aVar.getParent() instanceof View) {
            ((View) v9aVar.getParent()).invalidate();
        }
    }
}
