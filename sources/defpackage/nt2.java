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
    public final yla d;
    public final yla e;

    public nt2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new yla(tileMode);
        this.e = new yla(tileMode);
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(g6dVar.k, g6dVar);
        Bitmap bitmap = g6dVar.h;
        yla ylaVar = this.d;
        boolean c = f | ylaVar.c(bitmap);
        Bitmap d = g6dVar.d();
        yla ylaVar2 = this.e;
        boolean c2 = c | ylaVar2.c(d);
        BitmapShader bitmapShader = ylaVar.d;
        Matrix matrix = g6dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ylaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ylaVar.d, new ComposeShader(ylaVar2.d, ((yla) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, g6dVar);
    }
}
