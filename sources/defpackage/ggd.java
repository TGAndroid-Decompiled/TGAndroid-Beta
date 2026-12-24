package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class ggd extends View {
    public final mgd a;

    public ggd(mgd mgdVar, Context context) {
        super(context);
        this.a = mgdVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
