package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class sed extends kp {
    public final byte s;
    public final ved w;

    public sed(ved vedVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = vedVar;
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
        ved vedVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = vedVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, vedVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * vedVar.b0) + a;
                vedVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - vedVar.b0) * vedVar.k0.f(false, vedVar.i0);
                jp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                vedVar.c(f3, new red(drawable, (byte) 0), new a9d(this, canvas, (byte) 15));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - vedVar.b0) * vedVar.k0.f(false, vedVar.i0);
                jp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                vedVar.c(f4, new red(drawable2, (byte) 0), new a9d(this, canvas, (byte) 16));
                return;
        }
    }
}
