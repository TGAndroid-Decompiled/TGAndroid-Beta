package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class t8d extends View {
    public final byte a;
    public final v8d b;

    public t8d(v8d v8dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = v8dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        v8d v8dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!v8dVar.m0) {
                    i = v8dVar.n0;
                }
                v8dVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = cm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!v8dVar.m0) {
                    i = v8dVar.n0;
                }
                v8dVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
