package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class mv2 extends kv2 {
    public int d;
    public boolean e;
    public final byte f;

    public mv2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        switch (this.f) {
            case 0:
                u(canvas, m2fVar, m2fVar.b(), -16777216);
                return;
            default:
                u(canvas, m2fVar, m2fVar.e(), m2fVar.j);
                return;
        }
    }

    public final void u(Canvas canvas, m2f m2fVar, int i, int i2) {
        r(m2fVar.k, m2fVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((gva) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, m2fVar);
    }
}
