package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class mue extends View {
    public final byte a;
    public final oue b;

    public mue(oue oueVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = oueVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        oue oueVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!oueVar.m0) {
                    i = oueVar.n0;
                }
                oueVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = an.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!oueVar.m0) {
                    i = oueVar.n0;
                }
                oueVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
