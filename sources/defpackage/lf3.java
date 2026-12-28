package defpackage;

import android.content.Context;
import android.graphics.Matrix;
public final class lf3 implements ls6 {
    @Override
    public final Matrix a() {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    @Override
    public final float[] b(long j) {
        return rh4.a(this, j);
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
    public final vua e(int i, int i2) {
        return new vua(i, i2);
    }

    @Override
    public final l55 f(Context context, boolean z) {
        return rh4.c(this, context, z);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
