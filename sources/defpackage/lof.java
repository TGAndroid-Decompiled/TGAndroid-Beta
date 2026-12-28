package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class lof extends vo {
    public final byte s;
    public final oof w;

    public lof(oof oofVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = oofVar;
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
        oof oofVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = oofVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, oofVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * oofVar.b0) + a;
                oofVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - oofVar.b0) * oofVar.k0.f(false, oofVar.i0);
                uo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                oofVar.c(f3, new uce(drawable, (byte) 29), new qkf(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - oofVar.b0) * oofVar.k0.f(false, oofVar.i0);
                uo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                oofVar.c(f4, new uce(drawable2, (byte) 29), new qkf(this, canvas, (byte) 13));
                return;
        }
    }
}
