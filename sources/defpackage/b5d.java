package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class b5d extends jo {
    public final byte s;
    public final f5d w;

    public b5d(f5d f5dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = f5dVar;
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
        f5d f5dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = f5dVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, f5dVar.W / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * f5dVar.V) + a;
                f5dVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - f5dVar.V) * f5dVar.h0.f(false, f5dVar.f0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                f5dVar.c(f3, new ztb(drawable, (byte) 25), new dtc(this, canvas, (byte) 29));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - f5dVar.V) * f5dVar.h0.f(false, f5dVar.f0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                f5dVar.c(f4, new ztb(drawable2, (byte) 25), new c5d(this, canvas, (byte) 0));
                return;
        }
    }
}
