package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class scc extends ps2 {
    public final dia d;
    public final Matrix e;
    public final Matrix f;

    public scc() {
        super((byte) 2);
        this.d = new dia(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        Bitmap bitmap = t1dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(t1dVar.a);
        canvas.save();
        Matrix matrix = t1dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = t1dVar.d();
        dia diaVar = this.d;
        diaVar.c(d);
        Matrix matrix2 = t1dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = diaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = t1dVar.k;
        paint2.setAlpha(t1dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
