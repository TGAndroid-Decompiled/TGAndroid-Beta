package defpackage;

import android.content.Context;
import android.view.View;
public final class m5a extends pp8 {
    public final n5a N;

    public m5a(n5a n5aVar, Context context) {
        super(2, null, context);
        this.N = n5aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        n5a n5aVar = this.N;
        if (n5aVar.getParent() instanceof View) {
            ((View) n5aVar.getParent()).invalidate();
        }
    }
}
