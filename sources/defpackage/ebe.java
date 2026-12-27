package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class ebe extends kv2 {
    public final gva d;
    public final Matrix e;
    public final Matrix f;

    public ebe() {
        super((byte) 3);
        this.d = new gva(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        Bitmap bitmap = m2fVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(m2fVar.a);
        canvas.save();
        Matrix matrix = m2fVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = m2fVar.d();
        gva gvaVar = this.d;
        gvaVar.c(d);
        Matrix matrix2 = m2fVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = gvaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = m2fVar.k;
        paint2.setAlpha(m2fVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
