package defpackage;

import android.content.Context;
import android.graphics.Matrix;
public final class vd3 implements xp6 {
    @Override
    public final Matrix a() {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    @Override
    public final float[] b(long j) {
        return zo6.a(this, j);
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
    public final ypa e(int i, int i2) {
        return new ypa(i, i2);
    }

    @Override
    public final s25 f(Context context, boolean z) {
        return of4.b(this, context, z);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
