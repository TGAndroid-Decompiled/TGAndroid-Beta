package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class sv2 extends qv2 {
    public int d;
    public boolean e;
    public final byte f;

    public sv2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        switch (this.f) {
            case 0:
                u(canvas, vhdVar, vhdVar.b(), -16777216);
                return;
            default:
                u(canvas, vhdVar, vhdVar.e(), vhdVar.j);
                return;
        }
    }

    public final void u(Canvas canvas, vhd vhdVar, int i, int i2) {
        r(vhdVar.k, vhdVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((oua) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, vhdVar);
    }
}
