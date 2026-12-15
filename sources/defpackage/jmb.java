package defpackage;

import android.content.Context;
import android.view.View;
public final class jmb extends ck6 {
    public final kmb S;

    public jmb(kmb kmbVar, Context context, float f) {
        super(context, f);
        this.S = kmbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
