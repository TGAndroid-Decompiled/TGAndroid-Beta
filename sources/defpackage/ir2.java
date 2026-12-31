package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class ir2 extends gr2 {
    public int d;
    public boolean e;
    public final byte f;

    public ir2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        switch (this.f) {
            case 0:
                u(canvas, l4gVar, l4gVar.b(), -16777216);
                return;
            default:
                u(canvas, l4gVar, l4gVar.e(), l4gVar.j);
                return;
        }
    }

    public final void u(Canvas canvas, l4g l4gVar, int i, int i2) {
        r(l4gVar.k, l4gVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((gga) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, l4gVar);
    }
}
