package defpackage;

import android.content.Context;
import android.view.View;
public final class rba extends qv8 {
    public final sba N;

    public rba(sba sbaVar, Context context) {
        super(2, null, context);
        this.N = sbaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        sba sbaVar = this.N;
        if (sbaVar.getParent() instanceof View) {
            ((View) sbaVar.getParent()).invalidate();
        }
    }
}
