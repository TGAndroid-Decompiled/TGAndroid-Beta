package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class u0d extends View {
    public final a1d a;

    public u0d(a1d a1dVar, Context context) {
        super(context);
        this.a = a1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
