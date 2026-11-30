package defpackage;

import android.content.Context;
import android.view.View;
public final class n4a extends no8 {
    public final o4a N;

    public n4a(o4a o4aVar, Context context) {
        super(2, null, context);
        this.N = o4aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        o4a o4aVar = this.N;
        if (o4aVar.getParent() instanceof View) {
            ((View) o4aVar.getParent()).invalidate();
        }
    }
}
