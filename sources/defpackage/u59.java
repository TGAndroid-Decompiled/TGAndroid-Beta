package defpackage;

import java.util.concurrent.locks.ReentrantLock;
public final class u59 {
    public static final u59 x = new u59();
    public volatile int b;
    public int c;
    public int d;
    public int e;
    public t59 f;
    public long g;
    public int h;
    public int k;
    public int l;
    public double m;
    public double t;
    public boolean w;
    public final ReentrantLock a = new ReentrantLock();
    public double i = Double.NaN;
    public final float[] j = new float[1024];
    public final float[] n = new float[1024];
    public final float[] o = new float[1024];
    public final float[] p = new float[1024];
    public final float[] q = new float[512];
    public final float[] r = new float[512];
    public final float[] s = new float[512];
    public final s59 u = new s59();
    public final s59 v = new s59();

    public u59() {
        for (int i = 0; i < 1024; i++) {
            this.p[i] = (float) (0.5d - (Math.cos((i * 6.283185307179586d) / 1024.0d) * 0.5d));
        }
        for (int i2 = 0; i2 < 512; i2++) {
            double d = (i2 * (-6.283185307179586d)) / 1024.0d;
            this.q[i2] = (float) Math.cos(d);
            this.r[i2] = (float) Math.sin(d);
        }
    }

    public final void a(float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u59.a(float):void");
    }

    public final double b(double d) {
        int i = 0;
        double d2 = 0.0d;
        while (true) {
            s59 s59Var = this.u;
            if (i < s59Var.f) {
                double d3 = s59Var.d[i] - d;
                if (d3 > 0.0d && d3 < 3.0d) {
                    d2 += Math.sin(d3 * 13.0d) * Math.exp((-d3) / 0.32d) * s59Var.e[i];
                }
                i++;
            } else {
                return d2 * this.t;
            }
        }
    }
}
