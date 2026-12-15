package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class r1d extends jo {
    public final byte s;
    public final u1d w;

    public r1d(u1d u1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = u1dVar;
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
        u1d u1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = u1dVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, u1dVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * u1dVar.U) + a;
                u1dVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - u1dVar.U) * u1dVar.g0.e(false, u1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                u1dVar.c(e, new d3c(drawable, (byte) 17), new xxc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - u1dVar.U) * u1dVar.g0.e(false, u1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                u1dVar.c(e2, new d3c(drawable2, (byte) 17), new xxc(this, canvas, (byte) 13));
                return;
        }
    }
}
