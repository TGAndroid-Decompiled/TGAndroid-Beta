package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class r1d extends View {
    public final byte a;
    public final t1d b;

    public r1d(t1d t1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!t1dVar.j0) {
                    i = t1dVar.k0;
                }
                t1dVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!t1dVar.j0) {
                    i = t1dVar.k0;
                }
                t1dVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
