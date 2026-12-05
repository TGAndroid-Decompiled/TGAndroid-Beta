package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class n0d extends View {
    public final t0d a;

    public n0d(t0d t0dVar, Context context) {
        super(context);
        this.a = t0dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
