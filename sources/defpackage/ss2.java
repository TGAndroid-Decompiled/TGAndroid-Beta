package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class ss2 extends ps2 {
    public final dia d;
    public final dia e;

    public ss2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new dia(tileMode);
        this.e = new dia(tileMode);
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(t1dVar.k, t1dVar);
        Bitmap bitmap = t1dVar.h;
        dia diaVar = this.d;
        boolean c = f | diaVar.c(bitmap);
        Bitmap d = t1dVar.d();
        dia diaVar2 = this.e;
        boolean c2 = c | diaVar2.c(d);
        BitmapShader bitmapShader = diaVar.d;
        Matrix matrix = t1dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        diaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(diaVar.d, new ComposeShader(diaVar2.d, ((dia) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, t1dVar);
    }
}
