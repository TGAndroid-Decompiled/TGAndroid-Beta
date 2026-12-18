package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class ru2 extends pu2 {
    public int d;
    public boolean e;
    public final byte f;

    public ru2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    public final void u(Canvas canvas, qgd qgdVar, int i, int i2) {
        r(qgdVar.k, qgdVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((yta) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, qgdVar);
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        switch (this.f) {
            case 0:
                u(canvas, qgdVar, qgdVar.b(), -16777216);
                return;
            default:
                u(canvas, qgdVar, qgdVar.e(), qgdVar.j);
                return;
        }
    }
}
