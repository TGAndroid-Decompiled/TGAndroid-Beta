package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ctc extends View {
    public final byte a;
    public final etc b;

    public ctc(etc etcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = etcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!etcVar.h0) {
                    i = etcVar.i0;
                }
                etcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!etcVar.h0) {
                    i = etcVar.i0;
                }
                etcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
