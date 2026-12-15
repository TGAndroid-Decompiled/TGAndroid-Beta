package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
public final class i55 {
    public j55 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(j55 j55Var, Bitmap bitmap, float f, float f2) {
        long e = j55Var.e();
        j55 j55Var2 = this.b;
        Matrix matrix = this.a;
        if (j55Var2 == j55Var && this.c == e && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = j55Var;
        this.c = e;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        j55Var.m(this.d, height, f, f2, matrix);
        return matrix;
    }
}
