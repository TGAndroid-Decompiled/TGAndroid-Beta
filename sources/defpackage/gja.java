package defpackage;

import android.content.Context;
import android.view.View;
public final class gja extends e29 {
    public final hja Q;

    public gja(hja hjaVar, Context context) {
        super(2, null, context);
        this.Q = hjaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        hja hjaVar = this.Q;
        if (hjaVar.getParent() instanceof View) {
            ((View) hjaVar.getParent()).invalidate();
        }
    }
}
