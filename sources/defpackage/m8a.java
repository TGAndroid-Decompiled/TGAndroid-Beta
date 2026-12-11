package defpackage;

import android.content.Context;
import android.view.View;
public final class m8a extends ts8 {
    public final n8a N;

    public m8a(n8a n8aVar, Context context) {
        super(2, null, context);
        this.N = n8aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        n8a n8aVar = this.N;
        if (n8aVar.getParent() instanceof View) {
            ((View) n8aVar.getParent()).invalidate();
        }
    }
}
