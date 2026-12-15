package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class hc implements u6d {
    public final Paint a;
    public final RuntimeShader b;
    public final ama c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new ama(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, i6d i6dVar) {
        int i = i6dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(i6dVar.a);
        }
        canvas.drawRect(i6dVar.b, paint);
    }

    public final boolean b(i6d i6dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(i6dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(i6dVar.c);
        return true;
    }

    public final void c(String str, ama amaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!amaVar.c(bitmap) && !z) {
            return;
        }
        amaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, amaVar.d);
    }

    public final void d(i6d i6dVar) {
        Bitmap bitmap = i6dVar.k;
        Matrix matrix = i6dVar.d;
        ama amaVar = this.c;
        boolean c = amaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        amaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        ama.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (ama.a(fArr[0]) && ama.a(fArr[1])) {
            z = true;
        }
        if (amaVar.c != z) {
            amaVar.c = z;
            BitmapShader bitmapShader = amaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", amaVar.d);
    }
}
