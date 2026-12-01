package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class mwc extends hn {
    public final byte s;
    public final pwc w;

    public mwc(pwc pwcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = pwcVar;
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
        pwc pwcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = pwcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, pwcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * pwcVar.U) + a;
                pwcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - pwcVar.U) * pwcVar.g0.e(false, pwcVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                pwcVar.c(e, new lyb(drawable, (byte) 16), new olc(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - pwcVar.U) * pwcVar.g0.e(false, pwcVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                pwcVar.c(e2, new lyb(drawable2, (byte) 16), new olc(this, canvas, (byte) 22));
                return;
        }
    }
}
