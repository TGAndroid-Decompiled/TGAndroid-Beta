package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ewc extends View {
    public final byte a;
    public final gwc b;

    public ewc(gwc gwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = gwcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        gwc gwcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!gwcVar.j0) {
                    i = gwcVar.k0;
                }
                gwcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = am.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!gwcVar.j0) {
                    i = gwcVar.k0;
                }
                gwcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
