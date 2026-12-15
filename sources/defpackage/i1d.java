package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class i1d extends jo {
    public final byte s;
    public final l1d w;

    public i1d(l1d l1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = l1dVar;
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
        l1d l1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = l1dVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, l1dVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * l1dVar.U) + a;
                l1dVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - l1dVar.U) * l1dVar.g0.e(false, l1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                l1dVar.c(e, new v2c(drawable, (byte) 17), new qxc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - l1dVar.U) * l1dVar.g0.e(false, l1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                l1dVar.c(e2, new v2c(drawable2, (byte) 17), new qxc(this, canvas, (byte) 13));
                return;
        }
    }
}
