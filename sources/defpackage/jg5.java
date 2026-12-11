package defpackage;

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class jg5 {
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

    public jg5(int i) {
        this.i = i;
    }

    public final void a(float f) {
        float f2;
        int i = this.i;
        if (i == 0) {
            int i2 = this.j;
            int i3 = jwb.Ih;
            if (i2 != jwb.x0(null, i3, false) || this.k != jwb.x0(null, jwb.Jh, false)) {
                int x0 = jwb.x0(null, i3, false);
                this.j = x0;
                int x02 = jwb.x0(null, jwb.Jh, false);
                this.k = x02;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{x0, x02}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 1) {
            int i4 = this.j;
            int i5 = jwb.Kh;
            if (i4 != jwb.x0(null, i5, false) || this.k != jwb.x0(null, jwb.Lh, false)) {
                int x03 = jwb.x0(null, i5, false);
                this.j = x03;
                int x04 = jwb.x0(null, jwb.Lh, false);
                this.k = x04;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{x03, x04}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 3) {
            int i6 = this.j;
            int i7 = jwb.Xh;
            if (i6 != jwb.x0(null, i7, false) || this.k != jwb.x0(null, jwb.Yh, false) || this.l != jwb.x0(null, jwb.Zh, false)) {
                int x05 = jwb.x0(null, jwb.Yh, false);
                this.k = x05;
                int x06 = jwb.x0(null, jwb.Zh, false);
                this.l = x06;
                int x07 = jwb.x0(null, i7, false);
                this.j = x07;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{x05, x06, x07}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            return;
        }
        int M = am.M(130.0f);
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
        float g = ku2.g(0.32f, f, 16.0f, this.f);
        this.f = g;
        float f4 = this.e;
        if (g > f4) {
            this.f = f4;
            g = f4;
        }
        float interpolation = r63.g.getInterpolation(g / f4);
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
            this.a = xz6.d(secureRandom.nextInt(100), 0.1f, 100.0f, 0.2f);
            this.b = xz6.d(secureRandom.nextInt(100), 0.1f, 100.0f, 0.7f);
        } else if (i == 3) {
            SecureRandom secureRandom2 = Utilities.b;
            this.a = xz6.d(secureRandom2.nextInt(100), 0.1f, 100.0f, 0.6f);
            this.b = (secureRandom2.nextInt(100) * 0.1f) / 100.0f;
        } else {
            SecureRandom secureRandom3 = Utilities.b;
            this.a = j10.B(secureRandom3.nextInt(100), 100.0f, 0.2f, 0.8f);
            this.b = secureRandom3.nextInt(100) / 100.0f;
        }
    }
}
