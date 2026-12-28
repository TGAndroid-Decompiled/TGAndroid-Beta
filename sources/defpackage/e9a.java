package defpackage;

import android.content.Context;
import android.view.View;
public final class e9a extends qt8 {
    public final f9a Q;

    public e9a(f9a f9aVar, Context context) {
        super(2, null, context);
        this.Q = f9aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        f9a f9aVar = this.Q;
        if (f9aVar.getParent() instanceof View) {
            ((View) f9aVar.getParent()).invalidate();
        }
    }
}
