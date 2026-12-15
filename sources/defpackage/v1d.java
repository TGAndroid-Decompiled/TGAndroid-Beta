package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class v1d extends jo {
    public final byte s;
    public final y1d w;

    public v1d(y1d y1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = y1dVar;
    }

    public final void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        byte b = this.s;
        y1d y1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = y1dVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, y1dVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * y1dVar.U) + a;
                y1dVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - y1dVar.U) * y1dVar.g0.e(false, y1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                y1dVar.c(e, new h3c(drawable, (byte) 17), new kwc(this, canvas, (byte) 13));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - y1dVar.U) * y1dVar.g0.e(false, y1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                y1dVar.c(e2, new h3c(drawable2, (byte) 17), new kwc(this, canvas, (byte) 14));
                return;
        }
    }
}
