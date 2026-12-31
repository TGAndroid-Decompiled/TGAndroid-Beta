package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class hd implements x4g {
    public final Paint a;
    public final RuntimeShader b;
    public final gga c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new gga(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gd.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, l4g l4gVar) {
        int i = l4gVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nd.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(l4gVar.a);
        }
        canvas.drawRect(l4gVar.b, paint);
    }

    public final boolean b(l4g l4gVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(l4gVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(l4gVar.c);
        return true;
    }

    public final void c(String str, gga ggaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!ggaVar.c(bitmap) && !z) {
            return;
        }
        ggaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, ggaVar.d);
    }

    public final void d(l4g l4gVar) {
        Bitmap bitmap = l4gVar.k;
        Matrix matrix = l4gVar.d;
        gga ggaVar = this.c;
        boolean c = ggaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        ggaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        gga.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (gga.a(fArr[0]) && gga.a(fArr[1])) {
            z = true;
        }
        if (ggaVar.c != z) {
            ggaVar.c = z;
            BitmapShader bitmapShader = ggaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", ggaVar.d);
    }
}
