package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class fsf extends vo {
    public final byte s;
    public final isf w;

    public fsf(isf isfVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = isfVar;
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
        isf isfVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = isfVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, isfVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * isfVar.b0) + a;
                isfVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - isfVar.b0) * isfVar.k0.f(false, isfVar.i0);
                uo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                isfVar.c(f3, new nhf(drawable, (byte) 4), new lkf(this, canvas, (byte) 19));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - isfVar.b0) * isfVar.k0.f(false, isfVar.i0);
                uo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                isfVar.c(f4, new nhf(drawable2, (byte) 4), new lkf(this, canvas, (byte) 20));
                return;
        }
    }
}
