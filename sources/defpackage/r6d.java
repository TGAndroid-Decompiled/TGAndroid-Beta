package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class r6d extends View {
    public final x6d a;

    public r6d(x6d x6dVar, Context context) {
        super(context);
        this.a = x6dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
