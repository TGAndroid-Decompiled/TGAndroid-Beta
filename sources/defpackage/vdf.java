package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class vdf extends gr2 {
    public final gga d;
    public final Matrix e;
    public final Matrix f;

    public vdf() {
        super((byte) 3);
        this.d = new gga(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        Bitmap bitmap = l4gVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(l4gVar.a);
        canvas.save();
        Matrix matrix = l4gVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = l4gVar.d();
        gga ggaVar = this.d;
        ggaVar.c(d);
        Matrix matrix2 = l4gVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = ggaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = l4gVar.k;
        paint2.setAlpha(l4gVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
