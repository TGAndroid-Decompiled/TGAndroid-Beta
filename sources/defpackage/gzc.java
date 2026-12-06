package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class gzc extends ao {
    public final byte s;
    public final jzc w;

    public gzc(jzc jzcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = jzcVar;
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
        jzc jzcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = jzcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, jzcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * jzcVar.U) + a;
                jzcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - jzcVar.U) * jzcVar.g0.e(false, jzcVar.e0);
                zn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                jzcVar.c(e, new a1c(drawable, (byte) 16), new pxc(this, canvas, (byte) 2));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - jzcVar.U) * jzcVar.g0.e(false, jzcVar.e0);
                zn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                jzcVar.c(e2, new a1c(drawable2, (byte) 16), new pxc(this, canvas, (byte) 3));
                return;
        }
    }
}
