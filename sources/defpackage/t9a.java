package defpackage;

import android.content.Context;
import android.view.View;
public final class t9a extends wt8 {
    public final u9a N;

    public t9a(u9a u9aVar, Context context) {
        super(2, null, context);
        this.N = u9aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        u9a u9aVar = this.N;
        if (u9aVar.getParent() instanceof View) {
            ((View) u9aVar.getParent()).invalidate();
        }
    }
}
