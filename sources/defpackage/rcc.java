package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class rcc extends ps2 {
    public final cia d;
    public final Matrix e;
    public final Matrix f;

    public rcc() {
        super((byte) 2);
        this.d = new cia(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        Bitmap bitmap = s1dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(s1dVar.a);
        canvas.save();
        Matrix matrix = s1dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = s1dVar.d();
        cia ciaVar = this.d;
        ciaVar.c(d);
        Matrix matrix2 = s1dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = ciaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = s1dVar.k;
        paint2.setAlpha(s1dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
