package defpackage;

import android.content.Context;
import android.view.View;
public final class kib extends mh6 {
    public final lib S;

    public kib(lib libVar, Context context, float f) {
        super(context, f);
        this.S = libVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
