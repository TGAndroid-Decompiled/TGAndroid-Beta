package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class cfc extends ys2 {
    public final kka d;
    public final Matrix e;
    public final Matrix f;

    public cfc() {
        super((byte) 2);
        this.d = new kka(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        Bitmap bitmap = b4dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(b4dVar.a);
        canvas.save();
        Matrix matrix = b4dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = b4dVar.d();
        kka kkaVar = this.d;
        kkaVar.c(d);
        Matrix matrix2 = b4dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = kkaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = b4dVar.k;
        paint2.setAlpha(b4dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
