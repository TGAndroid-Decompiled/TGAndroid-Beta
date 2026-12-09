package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class ct2 extends zs2 {
    public final qka d;
    public final qka e;

    public ct2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new qka(tileMode);
        this.e = new qka(tileMode);
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(l4dVar.k, l4dVar);
        Bitmap bitmap = l4dVar.h;
        qka qkaVar = this.d;
        boolean c = f | qkaVar.c(bitmap);
        Bitmap d = l4dVar.d();
        qka qkaVar2 = this.e;
        boolean c2 = c | qkaVar2.c(d);
        BitmapShader bitmapShader = qkaVar.d;
        Matrix matrix = l4dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        qkaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(qkaVar.d, new ComposeShader(qkaVar2.d, ((qka) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, l4dVar);
    }
}
