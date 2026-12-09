package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class ifc extends zs2 {
    public final qka d;
    public final Matrix e;
    public final Matrix f;

    public ifc() {
        super((byte) 2);
        this.d = new qka(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        Bitmap bitmap = l4dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(l4dVar.a);
        canvas.save();
        Matrix matrix = l4dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = l4dVar.d();
        qka qkaVar = this.d;
        qkaVar.c(d);
        Matrix matrix2 = l4dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = qkaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = l4dVar.k;
        paint2.setAlpha(l4dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
