package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class t1d extends jo {
    public final byte s;
    public final w1d w;

    public t1d(w1d w1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = w1dVar;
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
        w1d w1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = w1dVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, w1dVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * w1dVar.U) + a;
                w1dVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - w1dVar.U) * w1dVar.g0.e(false, w1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                w1dVar.c(e, new f3c(drawable, (byte) 17), new iwc(this, canvas, (byte) 13));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - w1dVar.U) * w1dVar.g0.e(false, w1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                w1dVar.c(e2, new f3c(drawable2, (byte) 17), new iwc(this, canvas, (byte) 14));
                return;
        }
    }
}
