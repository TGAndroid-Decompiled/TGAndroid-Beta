package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class bt2 extends ys2 {
    public final kka d;
    public final kka e;

    public bt2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new kka(tileMode);
        this.e = new kka(tileMode);
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(b4dVar.k, b4dVar);
        Bitmap bitmap = b4dVar.h;
        kka kkaVar = this.d;
        boolean c = f | kkaVar.c(bitmap);
        Bitmap d = b4dVar.d();
        kka kkaVar2 = this.e;
        boolean c2 = c | kkaVar2.c(d);
        BitmapShader bitmapShader = kkaVar.d;
        Matrix matrix = b4dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        kkaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(kkaVar.d, new ComposeShader(kkaVar2.d, ((kka) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, b4dVar);
    }
}
