package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class chc extends kt2 {
    public final xla d;
    public final Matrix e;
    public final Matrix f;

    public chc() {
        super((byte) 2);
        this.d = new xla(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void H(Canvas canvas, e6d e6dVar) {
        Bitmap bitmap = e6dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(e6dVar.a);
        canvas.save();
        Matrix matrix = e6dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = e6dVar.d();
        xla xlaVar = this.d;
        xlaVar.c(d);
        Matrix matrix2 = e6dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = xlaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = e6dVar.k;
        paint2.setAlpha(e6dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
