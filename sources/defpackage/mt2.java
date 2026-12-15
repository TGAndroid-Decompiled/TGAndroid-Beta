package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class mt2 extends kt2 {
    public int d;
    public boolean e;
    public final byte f;

    public mt2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        switch (this.f) {
            case 0:
                h(canvas, u5dVar, u5dVar.b(), -16777216);
                return;
            default:
                h(canvas, u5dVar, u5dVar.e(), u5dVar.j);
                return;
        }
    }

    public final void h(Canvas canvas, u5d u5dVar, int i, int i2) {
        f(u5dVar.k, u5dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((ula) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, u5dVar);
    }
}
