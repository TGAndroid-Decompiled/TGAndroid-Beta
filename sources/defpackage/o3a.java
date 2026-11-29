package defpackage;

import android.content.Context;
import android.view.View;
public final class o3a extends on8 {
    public final p3a N;

    public o3a(p3a p3aVar, Context context) {
        super(2, null, context);
        this.N = p3aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        p3a p3aVar = this.N;
        if (p3aVar.getParent() instanceof View) {
            ((View) p3aVar.getParent()).invalidate();
        }
    }
}
