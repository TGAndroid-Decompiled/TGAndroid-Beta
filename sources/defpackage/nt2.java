package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class nt2 extends kt2 {
    public final ula d;
    public final ula e;

    public nt2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new ula(tileMode);
        this.e = new ula(tileMode);
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(u5dVar.k, u5dVar);
        Bitmap bitmap = u5dVar.h;
        ula ulaVar = this.d;
        boolean c = f | ulaVar.c(bitmap);
        Bitmap d = u5dVar.d();
        ula ulaVar2 = this.e;
        boolean c2 = c | ulaVar2.c(d);
        BitmapShader bitmapShader = ulaVar.d;
        Matrix matrix = u5dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ulaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ulaVar.d, new ComposeShader(ulaVar2.d, ((ula) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, u5dVar);
    }
}
