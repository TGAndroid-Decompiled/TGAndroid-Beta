package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class ixc extends vn {
    public final byte s;
    public final lxc w;

    public ixc(lxc lxcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = lxcVar;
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
        lxc lxcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = lxcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, lxcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * lxcVar.U) + a;
                lxcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - lxcVar.U) * lxcVar.g0.e(false, lxcVar.e0);
                un drawable = getDrawable();
                Objects.requireNonNull(drawable);
                lxcVar.c(e, new dzb(drawable, (byte) 16), new jmc(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - lxcVar.U) * lxcVar.g0.e(false, lxcVar.e0);
                un drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                lxcVar.c(e2, new dzb(drawable2, (byte) 16), new jmc(this, canvas, (byte) 22));
                return;
        }
    }
}
