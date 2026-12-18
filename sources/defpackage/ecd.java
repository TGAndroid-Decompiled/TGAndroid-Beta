package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class ecd extends ko {
    public final byte s;
    public final hcd w;

    public ecd(hcd hcdVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = hcdVar;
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
        hcd hcdVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = hcdVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, hcdVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * hcdVar.b0) + a;
                hcdVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - hcdVar.b0) * hcdVar.k0.e(false, hcdVar.i0);
                jo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                hcdVar.c(e, new t6c(drawable, (byte) 23), new mad(this, canvas, (byte) 4));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - hcdVar.b0) * hcdVar.k0.e(false, hcdVar.i0);
                jo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                hcdVar.c(e2, new t6c(drawable2, (byte) 23), new mad(this, canvas, (byte) 5));
                return;
        }
    }
}
