package defpackage;

import android.content.Context;
import android.view.View;
public final class g3a extends fn8 {
    public final h3a N;

    public g3a(h3a h3aVar, Context context) {
        super(2, null, context);
        this.N = h3aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        h3a h3aVar = this.N;
        if (h3aVar.getParent() instanceof View) {
            ((View) h3aVar.getParent()).invalidate();
        }
    }
}
