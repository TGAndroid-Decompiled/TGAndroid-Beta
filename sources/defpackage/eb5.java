package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
public final class eb5 {
    public fb5 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(fb5 fb5Var, Bitmap bitmap, float f, float f2) {
        long o = fb5Var.o();
        fb5 fb5Var2 = this.b;
        Matrix matrix = this.a;
        if (fb5Var2 == fb5Var && this.c == o && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = fb5Var;
        this.c = o;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        fb5Var.z(this.d, height, f, f2, matrix);
        return matrix;
    }
}
