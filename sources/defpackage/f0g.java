package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class f0g extends xo {
    public final byte s;
    public final i0g w;

    public f0g(i0g i0gVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = i0gVar;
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
        i0g i0gVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = i0gVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, i0gVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * i0gVar.b0) + a;
                i0gVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - i0gVar.b0) * i0gVar.k0.f(false, i0gVar.i0);
                wo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                i0gVar.c(f3, new gpf(drawable, (byte) 5), new psf(this, canvas, (byte) 19));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - i0gVar.b0) * i0gVar.k0.f(false, i0gVar.i0);
                wo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                i0gVar.c(f4, new gpf(drawable2, (byte) 5), new psf(this, canvas, (byte) 20));
                return;
        }
    }
}
