package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class rqc extends qv2 {
    public final oua d;
    public final Matrix e;
    public final Matrix f;

    public rqc() {
        super((byte) 3);
        this.d = new oua(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        Bitmap bitmap = vhdVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(vhdVar.a);
        canvas.save();
        Matrix matrix = vhdVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = vhdVar.d();
        oua ouaVar = this.d;
        ouaVar.c(d);
        Matrix matrix2 = vhdVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = ouaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = vhdVar.k;
        paint2.setAlpha(vhdVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
