package defpackage;
public final class sa9 {
    public final double[] a = new double[16];
    public final double[] b = new double[16];
    public final double[] c = new double[16];
    public final double[] d = new double[16];
    public final double[] e = new double[16];
    public final double[] f = new double[16];
    public final double[] g = new double[16];
    public final double[] h = new double[16];
    public final double[] i = new double[16];
    public final double[] j = new double[16];
    public final boolean[] k = new boolean[16];
    public final boolean[] l = new boolean[16];
    public final double[] m = new double[16];
    public final double[] n = new double[16];
    public boolean o;
    public double p;
    public double q;
    public double r;
    public double s;
    public double t;
    public double u;
    public double v;
    public long w;

    public sa9(long j) {
        boolean z;
        double a;
        double d;
        boolean z2;
        this.w = j;
        for (int i = 0; i < 16; i++) {
            double a2 = a() * 2.0d * 3.141592653589793d;
            double sqrt = (Math.sqrt(a()) * 0.62d) + 0.15d;
            boolean z3 = true;
            if (a() < 0.3d) {
                z = true;
            } else {
                z = false;
            }
            this.a[i] = Math.cos(a2) * sqrt;
            this.b[i] = Math.sin(a2) * sqrt;
            double[] dArr = this.e;
            if (z) {
                a = a() * 0.03d;
                d = 0.085d;
            } else {
                a = a() * 0.025d;
                d = 0.055d;
            }
            dArr[i] = a + d;
            this.f[i] = a() * 2.0d * 3.141592653589793d;
            this.g[i] = (a() - 0.5d) * 0.9d;
            this.h[i] = (a() - 0.5d) * 0.5d;
            this.i[i] = (a() * 0.5d) + 0.5d;
            boolean[] zArr = this.k;
            if (i % 3 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zArr[i] = z2;
            this.j[i] = z ? 1.3d : 0.9d;
            boolean[] zArr2 = this.l;
            if (i % 2 != 0) {
                z3 = false;
            }
            zArr2[i] = z3;
        }
    }

    public final double a() {
        long j = (this.w * 6364136223846793005L) + 1442695040888963407L;
        this.w = j;
        return (j >>> 11) / 9.007199254740992E15d;
    }
}
