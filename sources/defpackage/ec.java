package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class ec implements e2d {
    public final Paint a;
    public final RuntimeShader b;
    public final cia c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public ec(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new cia(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = dc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, s1d s1dVar) {
        int i = s1dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(jc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(s1dVar.a);
        }
        canvas.drawRect(s1dVar.b, paint);
    }

    public final void b(String str, cia ciaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!ciaVar.c(bitmap) && !z) {
            return;
        }
        ciaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, ciaVar.d);
    }

    public final void c(s1d s1dVar) {
        Bitmap bitmap = s1dVar.k;
        Matrix matrix = s1dVar.d;
        cia ciaVar = this.c;
        boolean c = ciaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        ciaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        cia.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (cia.a(fArr[0]) && cia.a(fArr[1])) {
            z = true;
        }
        if (ciaVar.c != z) {
            ciaVar.c = z;
            BitmapShader bitmapShader = ciaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", ciaVar.d);
    }
}
