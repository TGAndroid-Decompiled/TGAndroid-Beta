package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class v9d extends View {
    public final byte a;
    public final x9d b;

    public v9d(x9d x9dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x9dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        x9d x9dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!x9dVar.m0) {
                    i = x9dVar.n0;
                }
                x9dVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = cn.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!x9dVar.m0) {
                    i = x9dVar.n0;
                }
                x9dVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
