package defpackage;

import android.content.Context;
import android.view.View;
public final class p5a extends sp8 {
    public final q5a N;

    public p5a(q5a q5aVar, Context context) {
        super(2, null, context);
        this.N = q5aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        q5a q5aVar = this.N;
        if (q5aVar.getParent() instanceof View) {
            ((View) q5aVar.getParent()).invalidate();
        }
    }
}
