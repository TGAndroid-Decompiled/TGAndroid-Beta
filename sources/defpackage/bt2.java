package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class bt2 extends zs2 {
    public int d;
    public boolean e;
    public final byte f;

    public bt2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        switch (this.f) {
            case 0:
                h(canvas, l4dVar, l4dVar.b(), -16777216);
                return;
            default:
                h(canvas, l4dVar, l4dVar.e(), l4dVar.j);
                return;
        }
    }

    public final void h(Canvas canvas, l4d l4dVar, int i, int i2) {
        f(l4dVar.k, l4dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((qka) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, l4dVar);
    }
}
