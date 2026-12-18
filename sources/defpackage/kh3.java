package defpackage;

import android.content.Context;
import android.graphics.Matrix;
public final class kh3 implements gy6 {
    @Override
    public final Matrix a() {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    @Override
    public final float[] b(long j) {
        return nk4.a(this, j);
    }

    @Override
    public final int c() {
        return 9729;
    }

    @Override
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override
    public final h4b e(int i, int i2) {
        return new h4b(i, i2);
    }

    @Override
    public final k85 f(Context context, boolean z) {
        return nk4.c(this, context, z);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
