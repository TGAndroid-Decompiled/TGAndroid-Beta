package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class nqc extends View {
    public final byte a;
    public final pqc b;

    public nqc(pqc pqcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pqcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!pqcVar.h0) {
                    i = pqcVar.i0;
                }
                pqcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!pqcVar.h0) {
                    i = pqcVar.i0;
                }
                pqcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
