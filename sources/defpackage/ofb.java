package defpackage;

import android.content.Context;
import android.view.View;
public final class ofb extends kf6 {
    public final pfb S;

    public ofb(pfb pfbVar, Context context, float f) {
        super(context, f);
        this.S = pfbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
