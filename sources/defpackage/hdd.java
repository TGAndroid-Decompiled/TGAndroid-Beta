package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class hdd extends kp {
    public final byte s;
    public final kdd w;

    public hdd(kdd kddVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = kddVar;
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
        kdd kddVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = kddVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, kddVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * kddVar.b0) + a;
                kddVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - kddVar.b0) * kddVar.k0.f(false, kddVar.i0);
                jp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                kddVar.c(f3, new p0c(drawable, (byte) 29), new l9d(this, canvas, (byte) 13));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - kddVar.b0) * kddVar.k0.f(false, kddVar.i0);
                jp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                kddVar.c(f4, new p0c(drawable2, (byte) 29), new l9d(this, canvas, (byte) 14));
                return;
        }
    }
}
