package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class tvc extends View {
    public final byte a;
    public final vvc b;

    public tvc(vvc vvcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vvcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        vvc vvcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!vvcVar.j0) {
                    i = vvcVar.k0;
                }
                vvcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = ul.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!vvcVar.j0) {
                    i = vvcVar.k0;
                }
                vvcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
