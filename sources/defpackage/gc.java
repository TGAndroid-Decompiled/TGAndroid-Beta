package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class gc implements n4d {
    public final Paint a;
    public final RuntimeShader b;
    public final kka c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public gc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new kka(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = fc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, b4d b4dVar) {
        int i = b4dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(mc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(b4dVar.a);
        }
        canvas.drawRect(b4dVar.b, paint);
    }

    public final boolean b(b4d b4dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(b4dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(b4dVar.c);
        return true;
    }

    public final void c(String str, kka kkaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!kkaVar.c(bitmap) && !z) {
            return;
        }
        kkaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, kkaVar.d);
    }

    public final void d(b4d b4dVar) {
        Bitmap bitmap = b4dVar.k;
        Matrix matrix = b4dVar.d;
        kka kkaVar = this.c;
        boolean c = kkaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        kkaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        kka.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (kka.a(fArr[0]) && kka.a(fArr[1])) {
            z = true;
        }
        if (kkaVar.c != z) {
            kkaVar.c = z;
            BitmapShader bitmapShader = kkaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", kkaVar.d);
    }
}
