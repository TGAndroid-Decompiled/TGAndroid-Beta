package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class rs2 extends ps2 {
    public int d;
    public boolean e;
    public final byte f;

    public rs2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        switch (this.f) {
            case 0:
                h(canvas, s1dVar, s1dVar.b(), -16777216);
                return;
            default:
                h(canvas, s1dVar, s1dVar.e(), s1dVar.j);
                return;
        }
    }

    public final void h(Canvas canvas, s1d s1dVar, int i, int i2) {
        f(s1dVar.k, s1dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((cia) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, s1dVar);
    }
}
