package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class at2 extends ys2 {
    public int d;
    public boolean e;
    public final byte f;

    public at2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        switch (this.f) {
            case 0:
                h(canvas, b4dVar, b4dVar.b(), -16777216);
                return;
            default:
                h(canvas, b4dVar, b4dVar.e(), b4dVar.j);
                return;
        }
    }

    public final void h(Canvas canvas, b4d b4dVar, int i, int i2) {
        f(b4dVar.k, b4dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((kka) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, b4dVar);
    }
}
