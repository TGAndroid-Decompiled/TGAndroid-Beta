package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
public final class r55 {
    public s55 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(s55 s55Var, Bitmap bitmap, float f, float f2) {
        long h = s55Var.h();
        s55 s55Var2 = this.b;
        Matrix matrix = this.a;
        if (s55Var2 == s55Var && this.c == h && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = s55Var;
        this.c = h;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        s55Var.z(this.d, height, f, f2, matrix);
        return matrix;
    }
}
