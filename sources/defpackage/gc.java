package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class gc implements c4d {
    public final Paint a;
    public final RuntimeShader b;
    public final vja c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public gc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new vja(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = fc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, q3d q3dVar) {
        int i = q3dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(mc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(q3dVar.a);
        }
        canvas.drawRect(q3dVar.b, paint);
    }

    public final boolean b(q3d q3dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(q3dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(q3dVar.c);
        return true;
    }

    public final void c(String str, vja vjaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!vjaVar.c(bitmap) && !z) {
            return;
        }
        vjaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, vjaVar.d);
    }

    public final void d(q3d q3dVar) {
        Bitmap bitmap = q3dVar.k;
        Matrix matrix = q3dVar.d;
        vja vjaVar = this.c;
        boolean c = vjaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        vjaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        vja.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (vja.a(fArr[0]) && vja.a(fArr[1])) {
            z = true;
        }
        if (vjaVar.c != z) {
            vjaVar.c = z;
            BitmapShader bitmapShader = vjaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", vjaVar.d);
    }
}
