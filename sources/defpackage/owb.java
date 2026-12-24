package defpackage;

import android.content.Context;
import android.view.View;
public final class owb extends vq6 {
    public final pwb V;

    public owb(pwb pwbVar, Context context, float f) {
        super(context, f);
        this.V = pwbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
