package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class tof extends View {
    public final byte a;
    public final vof b;

    public tof(vof vofVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vofVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        vof vofVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!vofVar.m0) {
                    i = vofVar.n0;
                }
                vofVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!vofVar.m0) {
                    i = vofVar.n0;
                }
                vofVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
