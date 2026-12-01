package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class atc extends View {
    public final byte a;
    public final ctc b;

    public atc(ctc ctcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ctcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        ctc ctcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ctcVar.h0) {
                    i = ctcVar.i0;
                }
                ctcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ctcVar.h0) {
                    i = ctcVar.i0;
                }
                ctcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
