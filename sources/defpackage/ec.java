package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
public abstract class ec implements f2d {
    public final Paint a;
    public final RuntimeShader b;
    public final dia c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public ec(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new dia(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = dc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, t1d t1dVar) {
        int i = t1dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(kc.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(t1dVar.a);
        }
        canvas.drawRect(t1dVar.b, paint);
    }

    public final boolean b(t1d t1dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(t1dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(t1dVar.c);
        return true;
    }

    public final void c(String str, dia diaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (!diaVar.c(bitmap) && !z) {
            return;
        }
        diaVar.d.setLocalMatrix(matrix);
        this.b.setInputBuffer(str, diaVar.d);
    }

    public final void d(t1d t1dVar) {
        Bitmap bitmap = t1dVar.k;
        Matrix matrix = t1dVar.d;
        dia diaVar = this.c;
        boolean c = diaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (!c && matrix2.equals(matrix)) {
            return;
        }
        matrix2.set(matrix);
        diaVar.d.setLocalMatrix(matrix);
        float[] fArr = this.d;
        dia.d(matrix, fArr);
        boolean z = false;
        int i = 1;
        if (dia.a(fArr[0]) && dia.a(fArr[1])) {
            z = true;
        }
        if (diaVar.c != z) {
            diaVar.c = z;
            BitmapShader bitmapShader = diaVar.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (!z) {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
        this.b.setInputBuffer("shaderPattern", diaVar.d);
    }
}
