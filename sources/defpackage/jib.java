package defpackage;

import android.content.Context;
import android.view.View;
public final class jib extends lh6 {
    public final kib S;

    public jib(kib kibVar, Context context, float f) {
        super(context, f);
        this.S = kibVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
