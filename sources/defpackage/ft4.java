package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
public final class ft4 {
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
    public final int m = jwb.Mh;
    public final int n = jwb.Nh;
    public final int o = jwb.Oh;
    public final int p = jwb.Ph;
    public final int q = jwb.Xh;
    public final int r = jwb.Yh;
    public final int s = jwb.Zh;

    public ft4(int i) {
        this.i = i;
        a();
    }

    public final void a() {
        int i = this.i;
        if (i == 0) {
            int x0 = jwb.x0(null, this.m, false);
            this.j = x0;
            int x02 = jwb.x0(null, this.n, false);
            this.k = x02;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{x0, x02}, (float[]) null, Shader.TileMode.CLAMP);
        } else if (i == 1) {
            int x03 = jwb.x0(null, this.o, false);
            this.j = x03;
            int x04 = jwb.x0(null, this.p, false);
            this.k = x04;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{x03, x04}, (float[]) null, Shader.TileMode.CLAMP);
        } else if (i == 3) {
            int x05 = jwb.x0(null, this.q, false);
            this.j = x05;
            int x06 = jwb.x0(null, this.s, false);
            this.l = x06;
            int x07 = jwb.x0(null, this.r, false);
            this.k = x07;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{x05, x06, x07}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        }
    }

    public final void b(Paint paint) {
        int i = this.i;
        if (i != 0 && i != 1 && i != 3) {
            paint.setShader(null);
            paint.setColor(jwb.x0(null, jwb.Qh, false));
        } else if (!ae6.e(512)) {
            paint.setShader(null);
            int i2 = this.j;
            int i3 = this.k;
            if (i == 3) {
                paint.setColor(vo2.f(0.5f, vo2.f(0.5f, i2, i3), this.l));
            } else {
                paint.setColor(vo2.f(0.5f, i2, i3));
            }
        } else {
            paint.setShader(this.g);
        }
    }
}
