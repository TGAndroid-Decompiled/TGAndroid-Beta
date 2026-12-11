package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class e1d extends View {
    public final k1d a;

    public e1d(k1d k1dVar, Context context) {
        super(context);
        this.a = k1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
