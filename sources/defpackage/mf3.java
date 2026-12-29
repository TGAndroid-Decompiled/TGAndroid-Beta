package defpackage;

import android.content.Context;
import android.graphics.Matrix;
public final class mf3 implements st6 {
    @Override
    public final Matrix a() {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    @Override
    public final float[] b(long j) {
        return sh4.a(this, j);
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
    public final pwa e(int i, int i2) {
        return new pwa(i, i2);
    }

    @Override
    public final m55 f(Context context, boolean z) {
        return sh4.c(this, context, z);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
