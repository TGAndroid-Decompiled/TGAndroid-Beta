package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class t1g extends View {
    public final byte a;
    public final y1g b;

    public t1g(y1g y1gVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = y1gVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        switch (this.a) {
            case 0:
                y1g y1gVar = this.b;
                if (y1gVar.c1 > 0.0f) {
                    boolean z = y1gVar.b1;
                    float f4 = y1gVar.Y0;
                    if (z) {
                        pow = loa.B(f4, 2.0f, 3.0f, f4 * f4);
                    } else {
                        pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
                    }
                    boolean z2 = y1gVar.b1;
                    if (!z2 && pow < 1.0f) {
                        f = y1gVar.c1 * 1.2f * pow;
                    } else {
                        f = -1.0f;
                    }
                    float f5 = f;
                    x1g x1gVar = y1gVar.W0;
                    if (x1gVar != null && pow < 1.0f) {
                        if (z2) {
                            f3 = 1.0f - pow;
                        } else {
                            f3 = 1.0f;
                        }
                        canvas2 = canvas;
                        y1gVar.t(canvas2, x1gVar, f3, f5, true);
                    } else {
                        canvas2 = canvas;
                    }
                    x1g x1gVar2 = y1gVar.X0;
                    if (x1gVar2 != null) {
                        if (y1gVar.b1) {
                            f2 = pow;
                        } else {
                            f2 = 1.0f;
                        }
                        y1gVar.t(canvas2, x1gVar2, f2, f5, false);
                        return;
                    }
                    return;
                }
                return;
            default:
                this.b.s(canvas);
                return;
        }
    }
}
