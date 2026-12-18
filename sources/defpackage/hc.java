package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class hc implements chd {
    public final Paint a;
    public final RuntimeShader b;
    public final yta c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new yta(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, qgd qgdVar) {
        int i = qgdVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(qgdVar.a);
        }
        canvas.drawRect(qgdVar.b, paint);
    }

    public final boolean b(qgd qgdVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(qgdVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(qgdVar.c);
        return true;
    }

    public final void c(String str, yta ytaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!ytaVar.c(bitmap) && !z) {
            return;
        }
        ytaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, ytaVar.d);
    }

    public final void d(qgd qgdVar) {
        Bitmap bitmap = qgdVar.k;
        Matrix matrix = qgdVar.d;
        yta ytaVar = this.c;
        boolean c = ytaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        ytaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        yta.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (yta.a(fArr[0]) && yta.a(fArr[1])) {
            z = true;
        }
        if (ytaVar.c != z) {
            ytaVar.c = z;
            BitmapShader bitmapShader = ytaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", ytaVar.d);
    }
}
