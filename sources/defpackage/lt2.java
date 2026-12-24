package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class lt2 extends it2 {
    public final yna d;
    public final yna e;

    public lt2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new yna(tileMode);
        this.e = new yna(tileMode);
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(p9dVar.k, p9dVar);
        Bitmap bitmap = p9dVar.h;
        yna ynaVar = this.d;
        boolean c = f | ynaVar.c(bitmap);
        Bitmap d = p9dVar.d();
        yna ynaVar2 = this.e;
        boolean c2 = c | ynaVar2.c(d);
        BitmapShader bitmapShader = ynaVar.d;
        Matrix matrix = p9dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ynaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ynaVar.d, new ComposeShader(ynaVar2.d, ((yna) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, p9dVar);
    }
}
