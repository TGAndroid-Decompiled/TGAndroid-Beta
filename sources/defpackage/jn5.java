package defpackage;

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class jn5 {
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

    public jn5(int i) {
        this.i = i;
    }

    public final void a(float f) {
        float f2;
        int i = this.i;
        if (i == 0) {
            int i2 = this.j;
            int i3 = l8c.Ch;
            if (i2 != l8c.v0(null, i3, false) || this.k != l8c.v0(null, l8c.Dh, false)) {
                int v0 = l8c.v0(null, i3, false);
                this.j = v0;
                int v02 = l8c.v0(null, l8c.Dh, false);
                this.k = v02;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v0, v02}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 1) {
            int i4 = this.j;
            int i5 = l8c.Eh;
            if (i4 != l8c.v0(null, i5, false) || this.k != l8c.v0(null, l8c.Fh, false)) {
                int v03 = l8c.v0(null, i5, false);
                this.j = v03;
                int v04 = l8c.v0(null, l8c.Fh, false);
                this.k = v04;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v03, v04}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 3) {
            int i6 = this.j;
            int i7 = l8c.Rh;
            if (i6 != l8c.v0(null, i7, false) || this.k != l8c.v0(null, l8c.Sh, false) || this.l != l8c.v0(null, l8c.Th, false)) {
                int v05 = l8c.v0(null, l8c.Sh, false);
                this.k = v05;
                int v06 = l8c.v0(null, l8c.Th, false);
                this.l = v06;
                int v07 = l8c.v0(null, i7, false);
                this.j = v07;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v05, v06, v07}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            return;
        }
        int M = cn.M(130.0f);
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
        float i8 = ax2.i(0.32f, f, 16.0f, this.f);
        this.f = i8;
        float f4 = this.e;
        if (i8 > f4) {
            this.f = f4;
            i8 = f4;
        }
        float interpolation = m93.g.getInterpolation(i8 / f4);
        float f5 = M;
        float f6 = this.c;
        float f7 = ((((this.a - f6) * interpolation) + f6) * f5) - 200.0f;
        float f8 = this.d;
        float f9 = ((((this.b - f8) * interpolation) + f8) * f5) - 200.0f;
        if (i == 3) {
            f2 = 2.0f;
        } else {
            f2 = 1.5f;
        }
        float f10 = (f5 / 400.0f) * f2;
        Matrix matrix = this.h;
        matrix.reset();
        matrix.postTranslate(f7, f9);
        matrix.postScale(f10, f10, f7 + 200.0f, f9 + 200.0f);
        this.g.setLocalMatrix(matrix);
    }

    public final void b() {
        int i = this.i;
        if (i == 0) {
            SecureRandom secureRandom = Utilities.b;
            this.a = yz6.b(secureRandom.nextInt(100), 0.1f, 100.0f, 0.2f);
            this.b = yz6.b(secureRandom.nextInt(100), 0.1f, 100.0f, 0.7f);
        } else if (i == 3) {
            SecureRandom secureRandom2 = Utilities.b;
            this.a = yz6.b(secureRandom2.nextInt(100), 0.1f, 100.0f, 0.6f);
            this.b = (secureRandom2.nextInt(100) * 0.1f) / 100.0f;
        } else {
            SecureRandom secureRandom3 = Utilities.b;
            this.a = y50.B(secureRandom3.nextInt(100), 100.0f, 0.2f, 0.8f);
            this.b = secureRandom3.nextInt(100) / 100.0f;
        }
    }
}
