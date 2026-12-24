package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class kt2 extends it2 {
    public int d;
    public boolean e;
    public final byte f;

    public kt2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        switch (this.f) {
            case 0:
                h(canvas, p9dVar, p9dVar.b(), -16777216);
                return;
            default:
                h(canvas, p9dVar, p9dVar.e(), p9dVar.j);
                return;
        }
    }

    public final void h(Canvas canvas, p9d p9dVar, int i, int i2) {
        f(p9dVar.k, p9dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((yna) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, p9dVar);
    }
}
