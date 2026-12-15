package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class kyc extends View {
    public final byte a;
    public final myc b;

    public kyc(myc mycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mycVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        myc mycVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!mycVar.j0) {
                    i = mycVar.k0;
                }
                mycVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!mycVar.j0) {
                    i = mycVar.k0;
                }
                mycVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
