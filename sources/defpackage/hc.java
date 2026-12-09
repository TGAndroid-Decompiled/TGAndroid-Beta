package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class hc implements x4d {
    public final Paint a;
    public final RuntimeShader b;
    public final qka c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new qka(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, l4d l4dVar) {
        int i = l4dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(l4dVar.a);
        }
        canvas.drawRect(l4dVar.b, paint);
    }

    public final boolean b(l4d l4dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(l4dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(l4dVar.c);
        return true;
    }

    public final void c(String str, qka qkaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!qkaVar.c(bitmap) && !z) {
            return;
        }
        qkaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, qkaVar.d);
    }

    public final void d(l4d l4dVar) {
        Bitmap bitmap = l4dVar.k;
        Matrix matrix = l4dVar.d;
        qka qkaVar = this.c;
        boolean c = qkaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        qkaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        qka.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (qka.a(fArr[0]) && qka.a(fArr[1])) {
            z = true;
        }
        if (qkaVar.c != z) {
            qkaVar.c = z;
            BitmapShader bitmapShader = qkaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", qkaVar.d);
    }
}
