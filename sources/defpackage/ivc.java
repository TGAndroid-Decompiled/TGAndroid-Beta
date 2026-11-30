package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class ivc extends in {
    public final byte s;
    public final lvc w;

    public ivc(lvc lvcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = lvcVar;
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
        lvc lvcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = lvcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, lvcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * lvcVar.U) + a;
                lvcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - lvcVar.U) * lvcVar.g0.e(false, lvcVar.e0);
                hn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                lvcVar.c(e, new dxb(drawable, (byte) 16), new nnc(this, canvas, (byte) 20));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - lvcVar.U) * lvcVar.g0.e(false, lvcVar.e0);
                hn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                lvcVar.c(e2, new dxb(drawable2, (byte) 16), new nnc(this, canvas, (byte) 21));
                return;
        }
    }
}
