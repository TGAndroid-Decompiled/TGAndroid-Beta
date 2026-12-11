package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class qzc extends io {
    public final byte s;
    public final tzc w;

    public qzc(tzc tzcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = tzcVar;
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
        tzc tzcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = tzcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, tzcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * tzcVar.U) + a;
                tzcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - tzcVar.U) * tzcVar.g0.e(false, tzcVar.e0);
                ho drawable = getDrawable();
                Objects.requireNonNull(drawable);
                tzcVar.c(e, new cyb(drawable, (byte) 18), new xvc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - tzcVar.U) * tzcVar.g0.e(false, tzcVar.e0);
                ho drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                tzcVar.c(e2, new cyb(drawable2, (byte) 18), new xvc(this, canvas, (byte) 13));
                return;
        }
    }
}
