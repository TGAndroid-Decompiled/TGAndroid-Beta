package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class iwc extends hn {
    public final byte s;
    public final lwc w;

    public iwc(lwc lwcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = lwcVar;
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
        lwc lwcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = lwcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, lwcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * lwcVar.U) + a;
                lwcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - lwcVar.U) * lwcVar.g0.e(false, lwcVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                lwcVar.c(e, new vxb(drawable, (byte) 17), new ooc(this, canvas, (byte) 20));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - lwcVar.U) * lwcVar.g0.e(false, lwcVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                lwcVar.c(e2, new vxb(drawable2, (byte) 17), new ooc(this, canvas, (byte) 21));
                return;
        }
    }
}
