package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class lwc extends hn {
    public final byte s;
    public final owc w;

    public lwc(owc owcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = owcVar;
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
        owc owcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = owcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, owcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * owcVar.U) + a;
                owcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - owcVar.U) * owcVar.g0.e(false, owcVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                owcVar.c(e, new yxb(drawable, (byte) 17), new roc(this, canvas, (byte) 20));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - owcVar.U) * owcVar.g0.e(false, owcVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                owcVar.c(e2, new yxb(drawable2, (byte) 17), new roc(this, canvas, (byte) 21));
                return;
        }
    }
}
