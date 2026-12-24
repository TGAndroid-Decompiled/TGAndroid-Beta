package defpackage;

import android.content.Context;
import android.view.View;
public final class tob extends tk6 {
    public final uob S;

    public tob(uob uobVar, Context context, float f) {
        super(context, f);
        this.S = uobVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
