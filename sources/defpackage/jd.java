package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class jd implements rjd {
    public final Paint a;
    public final RuntimeShader b;
    public final ova c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public jd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new ova(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = id.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, fjd fjdVar) {
        int i = fjdVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(pd.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(fjdVar.a);
        }
        canvas.drawRect(fjdVar.b, paint);
    }

    public final boolean b(fjd fjdVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(fjdVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(fjdVar.c);
        return true;
    }

    public final void c(String str, ova ovaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!ovaVar.c(bitmap) && !z) {
            return;
        }
        ovaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, ovaVar.d);
    }

    public final void d(fjd fjdVar) {
        Bitmap bitmap = fjdVar.k;
        Matrix matrix = fjdVar.d;
        ova ovaVar = this.c;
        boolean c = ovaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        ovaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        ova.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (ova.a(fArr[0]) && ova.a(fArr[1])) {
            z = true;
        }
        if (ovaVar.c != z) {
            ovaVar.c = z;
            BitmapShader bitmapShader = ovaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", ovaVar.d);
    }
}
