package defpackage;

import android.content.Context;
import android.view.View;
public final class qha extends r09 {
    public final rha Q;

    public qha(rha rhaVar, Context context) {
        super(2, null, context);
        this.Q = rhaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        rha rhaVar = this.Q;
        if (rhaVar.getParent() instanceof View) {
            ((View) rhaVar.getParent()).invalidate();
        }
    }
}
