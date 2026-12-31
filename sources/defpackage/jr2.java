package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class jr2 extends gr2 {
    public final gga d;
    public final gga e;

    public jr2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new gga(tileMode);
        this.e = new gga(tileMode);
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(l4gVar.k, l4gVar);
        Bitmap bitmap = l4gVar.h;
        gga ggaVar = this.d;
        boolean c = r | ggaVar.c(bitmap);
        Bitmap d = l4gVar.d();
        gga ggaVar2 = this.e;
        boolean c2 = c | ggaVar2.c(d);
        BitmapShader bitmapShader = ggaVar.d;
        Matrix matrix = l4gVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ggaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ggaVar.d, new ComposeShader(ggaVar2.d, ((gga) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, l4gVar);
    }
}
