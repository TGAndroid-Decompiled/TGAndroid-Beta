package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class asc extends sv2 {
    public final ova d;
    public final Matrix e;
    public final Matrix f;

    public asc() {
        super((byte) 3);
        this.d = new ova(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        Bitmap bitmap = fjdVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(fjdVar.a);
        canvas.save();
        Matrix matrix = fjdVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = fjdVar.d();
        ova ovaVar = this.d;
        ovaVar.c(d);
        Matrix matrix2 = fjdVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = ovaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = fjdVar.k;
        paint2.setAlpha(fjdVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
