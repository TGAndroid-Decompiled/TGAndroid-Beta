package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class n1d extends View {
    public final t1d a;

    public n1d(t1d t1dVar, Context context) {
        super(context);
        this.a = t1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
