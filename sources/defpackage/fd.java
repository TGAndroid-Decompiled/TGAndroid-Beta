package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class fd implements exf {
    public final Paint a;
    public final RuntimeShader b;
    public final rma c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public fd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new rma(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = ed.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, rwf rwfVar) {
        int i = rwfVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(ld.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(rwfVar.a);
        }
        canvas.drawRect(rwfVar.b, paint);
    }

    public final boolean b(rwf rwfVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(rwfVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(rwfVar.c);
        return true;
    }

    public final void c(String str, rma rmaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!rmaVar.c(bitmap) && !z) {
            return;
        }
        rmaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, rmaVar.d);
    }

    public final void d(rwf rwfVar) {
        Bitmap bitmap = rwfVar.k;
        Matrix matrix = rwfVar.d;
        rma rmaVar = this.c;
        boolean c = rmaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        rmaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        rma.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (rma.a(fArr[0]) && rma.a(fArr[1])) {
            z = true;
        }
        if (rmaVar.c != z) {
            rmaVar.c = z;
            BitmapShader bitmapShader = rmaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", rmaVar.d);
    }
}
