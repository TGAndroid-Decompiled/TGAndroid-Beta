package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class huc extends jo {
    public final byte s;
    public final kuc w;

    public huc(kuc kucVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = kucVar;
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
        kuc kucVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = kucVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, kucVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * kucVar.U) + a;
                kucVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - kucVar.U) * kucVar.g0.e(false, kucVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                kucVar.c(e, new lrb(drawable, (byte) 19), new xmc(this, canvas, (byte) 17));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - kucVar.U) * kucVar.g0.e(false, kucVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                kucVar.c(e2, new lrb(drawable2, (byte) 19), new xmc(this, canvas, (byte) 18));
                return;
        }
    }
}
