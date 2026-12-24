package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class ujc extends it2 {
    public final yna d;
    public final Matrix e;
    public final Matrix f;

    public ujc() {
        super((byte) 2);
        this.d = new yna(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        Bitmap bitmap = p9dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(p9dVar.a);
        canvas.save();
        Matrix matrix = p9dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = p9dVar.d();
        yna ynaVar = this.d;
        ynaVar.c(d);
        Matrix matrix2 = p9dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = ynaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = p9dVar.k;
        paint2.setAlpha(p9dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
