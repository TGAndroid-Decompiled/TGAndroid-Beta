package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class nwc extends View {
    public final byte a;
    public final pwc b;

    public nwc(pwc pwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pwcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        pwc pwcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!pwcVar.j0) {
                    i = pwcVar.k0;
                }
                pwcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!pwcVar.j0) {
                    i = pwcVar.k0;
                }
                pwcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
