package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class jd implements y2f {
    public final Paint a;
    public final RuntimeShader b;
    public final gva c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public jd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new gva(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = id.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, m2f m2fVar) {
        int i = m2fVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(pd.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(m2fVar.a);
        }
        canvas.drawRect(m2fVar.b, paint);
    }

    public final boolean b(m2f m2fVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(m2fVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(m2fVar.c);
        return true;
    }

    public final void c(String str, gva gvaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!gvaVar.c(bitmap) && !z) {
            return;
        }
        gvaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, gvaVar.d);
    }

    public final void d(m2f m2fVar) {
        Bitmap bitmap = m2fVar.k;
        Matrix matrix = m2fVar.d;
        gva gvaVar = this.c;
        boolean c = gvaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        gvaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        gva.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (gva.a(fArr[0]) && gva.a(fArr[1])) {
            z = true;
        }
        if (gvaVar.c != z) {
            gvaVar.c = z;
            BitmapShader bitmapShader = gvaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", gvaVar.d);
    }
}
