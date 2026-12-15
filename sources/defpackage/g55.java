package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
public final class g55 {
    public h55 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(h55 h55Var, Bitmap bitmap, float f, float f2) {
        long e = h55Var.e();
        h55 h55Var2 = this.b;
        Matrix matrix = this.a;
        if (h55Var2 == h55Var && this.c == e && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = h55Var;
        this.c = e;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        h55Var.m(this.d, height, f, f2, matrix);
        return matrix;
    }
}
