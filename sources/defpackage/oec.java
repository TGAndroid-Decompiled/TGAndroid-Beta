package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class oec extends us2 {
    public final vja d;
    public final Matrix e;
    public final Matrix f;

    public oec() {
        super((byte) 2);
        this.d = new vja(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        Bitmap bitmap = q3dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(q3dVar.a);
        canvas.save();
        Matrix matrix = q3dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = q3dVar.d();
        vja vjaVar = this.d;
        vjaVar.c(d);
        Matrix matrix2 = q3dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = vjaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = q3dVar.k;
        paint2.setAlpha(q3dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
