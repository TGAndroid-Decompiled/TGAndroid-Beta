package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class ghc extends kt2 {
    public final ama d;
    public final Matrix e;
    public final Matrix f;

    public ghc() {
        super((byte) 2);
        this.d = new ama(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        Bitmap bitmap = i6dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(i6dVar.a);
        canvas.save();
        Matrix matrix = i6dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = i6dVar.d();
        ama amaVar = this.d;
        amaVar.c(d);
        Matrix matrix2 = i6dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = amaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = i6dVar.k;
        paint2.setAlpha(i6dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
