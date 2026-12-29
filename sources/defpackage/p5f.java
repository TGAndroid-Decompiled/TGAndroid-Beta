package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class p5f extends ws2 {
    public final rma d;
    public final Matrix e;
    public final Matrix f;

    public p5f() {
        super((byte) 3);
        this.d = new rma(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        Bitmap bitmap = rwfVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(rwfVar.a);
        canvas.save();
        Matrix matrix = rwfVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = rwfVar.d();
        rma rmaVar = this.d;
        rmaVar.c(d);
        Matrix matrix2 = rwfVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = rmaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = rwfVar.k;
        paint2.setAlpha(rwfVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
