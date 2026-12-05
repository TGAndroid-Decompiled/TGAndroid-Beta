package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class mvc extends View {
    public final byte a;
    public final ovc b;

    public mvc(ovc ovcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ovcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        ovc ovcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ovcVar.j0) {
                    i = ovcVar.k0;
                }
                ovcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = pl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ovcVar.j0) {
                    i = ovcVar.k0;
                }
                ovcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
