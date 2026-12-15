package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class hc implements q6d {
    public final Paint a;
    public final RuntimeShader b;
    public final xla c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new xla(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, e6d e6dVar) {
        int i = e6dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(e6dVar.a);
        }
        canvas.drawRect(e6dVar.b, paint);
    }

    public final boolean b(e6d e6dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(e6dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(e6dVar.c);
        return true;
    }

    public final void c(String str, xla xlaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!xlaVar.c(bitmap) && !z) {
            return;
        }
        xlaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, xlaVar.d);
    }

    public final void d(e6d e6dVar) {
        Bitmap bitmap = e6dVar.k;
        Matrix matrix = e6dVar.d;
        xla xlaVar = this.c;
        boolean c = xlaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        xlaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        xla.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (xla.a(fArr[0]) && xla.a(fArr[1])) {
            z = true;
        }
        if (xlaVar.c != z) {
            xlaVar.c = z;
            BitmapShader bitmapShader = xlaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", xlaVar.d);
    }
}
