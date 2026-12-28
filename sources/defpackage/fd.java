package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class fd implements jtf {
    public final Paint a;
    public final RuntimeShader b;
    public final wka c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public fd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new wka(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = ed.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, xsf xsfVar) {
        int i = xsfVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(ld.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(xsfVar.a);
        }
        canvas.drawRect(xsfVar.b, paint);
    }

    public final boolean b(xsf xsfVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(xsfVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(xsfVar.c);
        return true;
    }

    public final void c(String str, wka wkaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!wkaVar.c(bitmap) && !z) {
            return;
        }
        wkaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, wkaVar.d);
    }

    public final void d(xsf xsfVar) {
        Bitmap bitmap = xsfVar.k;
        Matrix matrix = xsfVar.d;
        wka wkaVar = this.c;
        boolean c = wkaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        wkaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        wka.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (wka.a(fArr[0]) && wka.a(fArr[1])) {
            z = true;
        }
        if (wkaVar.c != z) {
            wkaVar.c = z;
            BitmapShader bitmapShader = wkaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", wkaVar.d);
    }
}
