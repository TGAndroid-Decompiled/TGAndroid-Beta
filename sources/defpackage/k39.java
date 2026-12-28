package defpackage;
public final class k39 {
    public final double a;
    public int b;
    public int i;
    public boolean j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public double r;
    public double s;
    public int t;
    public int u;
    public double v;
    public int w;
    public float[] x;
    public double y;
    public double[] c = new double[1024];
    public float[] d = new float[1024];
    public float[] e = new float[1024];
    public float[] f = new float[1024];
    public float[] g = new float[1024];
    public float[] h = new float[1024];
    public double z = Double.NEGATIVE_INFINITY;
    public final double[] A = new double[3];
    public final float[] B = new float[3];

    public k39(double d) {
        this.a = d;
    }

    public static float a(float[] fArr, double d) {
        int i;
        int floor = (int) Math.floor(d);
        if (floor >= 0 && (i = floor + 1) < fArr.length) {
            float f = (float) (d - floor);
            return (fArr[i] * f) + ((1.0f - f) * fArr[floor]);
        }
        return 0.0f;
    }

    public static double e(double d) {
        double min = Math.min(d / 0.08d, 1.0d);
        double d2 = min * min;
        return Math.exp((-Math.max(d - 0.08d, 0.0d)) / 0.28d) * (3.0d - (min * 2.0d)) * d2;
    }

    public static float g(float f, float f2, double d, double d2, double d3) {
        float exp = (float) (1.0d - Math.exp((-1.0d) / (d * d3)));
        float exp2 = (float) (1.0d - Math.exp((-1.0d) / (d2 * d3)));
        float f3 = f2 - f;
        if (f2 <= f) {
            exp = exp2;
        }
        return (f3 * exp) + f;
    }

    public final int b(double d) {
        int i = this.b;
        if (i != 0) {
            int i2 = 0;
            if (d >= this.c[0]) {
                int i3 = i - 1;
                while (i2 < i3) {
                    int i4 = ((i2 + i3) + 1) / 2;
                    if (this.c[i4] <= d) {
                        i2 = i4;
                    } else {
                        i3 = i4 - 1;
                    }
                }
                return i2;
            }
            return -1;
        }
        return -1;
    }

    public final int c(double d) {
        return this.t + ((int) Math.floor(((d - this.s) / this.r) + 1.0E-9d));
    }

    public final boolean d(double r23, defpackage.j39 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k39.d(double, j39):boolean");
    }

    public final void f() {
        if (!this.j) {
            return;
        }
        while (true) {
            int i = this.i;
            if (i < this.b) {
                float f = this.o;
                float f2 = this.d[i];
                float f3 = this.k;
                this.o = g(f, Math.min(Math.max((f2 - f3) / Math.max(this.l - f3, 0.001f), 0.0f), 1.0f), 0.02d, 0.18d, this.a);
                float f4 = this.p;
                float f5 = this.e[i];
                float f6 = this.m;
                float g = g(f4, Math.min(Math.max((f5 - f6) / Math.max(this.n - f6, 0.001f), 0.0f), 1.0f), 0.05d, 0.4d, this.a);
                this.p = g;
                this.g[i] = this.o;
                this.h[i] = g;
                this.i++;
            } else {
                return;
            }
        }
    }
}
