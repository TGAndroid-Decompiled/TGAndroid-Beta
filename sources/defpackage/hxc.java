package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class hxc extends un {
    public final byte s;
    public final kxc w;

    public hxc(kxc kxcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = kxcVar;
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
        kxc kxcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = kxcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, kxcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * kxcVar.U) + a;
                kxcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - kxcVar.U) * kxcVar.g0.e(false, kxcVar.e0);
                tn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                kxcVar.c(e, new dzb(drawable, (byte) 16), new imc(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - kxcVar.U) * kxcVar.g0.e(false, kxcVar.e0);
                tn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                kxcVar.c(e2, new dzb(drawable2, (byte) 16), new imc(this, canvas, (byte) 22));
                return;
        }
    }
}
