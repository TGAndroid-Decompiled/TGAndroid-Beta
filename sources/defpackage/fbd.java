package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class fbd extends View {
    public final byte a;
    public final hbd b;

    public fbd(hbd hbdVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hbdVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        hbd hbdVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!hbdVar.m0) {
                    i = hbdVar.n0;
                }
                hbdVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = cn.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!hbdVar.m0) {
                    i = hbdVar.n0;
                }
                hbdVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
