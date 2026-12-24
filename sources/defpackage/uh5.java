package defpackage;

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class uh5 {
    public float c;
    public float d;
    public float e;
    public float f;
    public RadialGradient g;
    public final int i;
    public int j;
    public int k;
    public int l;
    public float a = -1.0f;
    public float b = -1.0f;
    public final Matrix h = new Matrix();

    public uh5(int i) {
        this.i = i;
    }

    public final void a(float f) {
        float f2;
        int i = this.i;
        if (i == 0) {
            int i2 = this.j;
            int i3 = p0c.Ch;
            if (i2 != p0c.v0(null, i3, false) || this.k != p0c.v0(null, p0c.Dh, false)) {
                int v0 = p0c.v0(null, i3, false);
                this.j = v0;
                int v02 = p0c.v0(null, p0c.Dh, false);
                this.k = v02;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v0, v02}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 1) {
            int i4 = this.j;
            int i5 = p0c.Eh;
            if (i4 != p0c.v0(null, i5, false) || this.k != p0c.v0(null, p0c.Fh, false)) {
                int v03 = p0c.v0(null, i5, false);
                this.j = v03;
                int v04 = p0c.v0(null, p0c.Fh, false);
                this.k = v04;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v03, v04}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 3) {
            int i6 = this.j;
            int i7 = p0c.Rh;
            if (i6 != p0c.v0(null, i7, false) || this.k != p0c.v0(null, p0c.Sh, false) || this.l != p0c.v0(null, p0c.Th, false)) {
                int v05 = p0c.v0(null, p0c.Sh, false);
                this.k = v05;
                int v06 = p0c.v0(null, p0c.Th, false);
                this.l = v06;
                int v07 = p0c.v0(null, i7, false);
                this.j = v07;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v05, v06, v07}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            return;
        }
        int M = bm.M(130.0f);
        float f3 = this.e;
        if (f3 == 0.0f || this.f >= f3) {
            this.e = Utilities.b.nextInt(700) + 500;
            this.f = 0.0f;
            if (this.a == -1.0f) {
                b();
            }
            this.c = this.a;
            this.d = this.b;
            b();
        }
        float f4 = xu2.f(0.32f, f, 16.0f, this.f);
        this.f = f4;
        float f5 = this.e;
        if (f4 > f5) {
            this.f = f5;
            f4 = f5;
        }
        float interpolation = a73.g.getInterpolation(f4 / f5);
        float f6 = M;
        float f7 = this.c;
        float f8 = ((((this.a - f7) * interpolation) + f7) * f6) - 200.0f;
        float f9 = this.d;
        float f10 = ((((this.b - f9) * interpolation) + f9) * f6) - 200.0f;
        if (i == 3) {
            f2 = 2.0f;
        } else {
            f2 = 1.5f;
        }
        float f11 = (f6 / 400.0f) * f2;
        Matrix matrix = this.h;
        matrix.reset();
        matrix.postTranslate(f8, f10);
        matrix.postScale(f11, f11, f8 + 200.0f, f10 + 200.0f);
        this.g.setLocalMatrix(matrix);
    }

    public final void b() {
        int i = this.i;
        if (i == 0) {
            SecureRandom secureRandom = Utilities.b;
            this.a = ho4.A(secureRandom.nextInt(100), 0.1f, 100.0f, 0.2f);
            this.b = ho4.A(secureRandom.nextInt(100), 0.1f, 100.0f, 0.7f);
        } else if (i == 3) {
            SecureRandom secureRandom2 = Utilities.b;
            this.a = ho4.A(secureRandom2.nextInt(100), 0.1f, 100.0f, 0.6f);
            this.b = (secureRandom2.nextInt(100) * 0.1f) / 100.0f;
        } else {
            SecureRandom secureRandom3 = Utilities.b;
            this.a = o40.B(secureRandom3.nextInt(100), 100.0f, 0.2f, 0.8f);
            this.b = secureRandom3.nextInt(100) / 100.0f;
        }
    }
}
