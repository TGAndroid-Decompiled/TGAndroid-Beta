package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class ss2 extends qs2 {
    public int d;
    public boolean e;
    public final byte f;

    public ss2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        switch (this.f) {
            case 0:
                h(canvas, t1dVar, t1dVar.b(), -16777216);
                return;
            default:
                h(canvas, t1dVar, t1dVar.e(), t1dVar.j);
                return;
        }
    }

    public final void h(Canvas canvas, t1d t1dVar, int i, int i2) {
        f(t1dVar.k, t1dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((dia) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, t1dVar);
    }
}
