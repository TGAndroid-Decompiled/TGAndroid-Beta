package defpackage;

import java.util.ArrayList;
public final class gb4 {
    public final cb4 a;
    public final long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public float j;
    public float k;
    public float m;
    public float n;
    public float o;
    public long p;
    public final hb4 q;
    public final long b = hb4.g.nextLong();
    public final ArrayList i = new ArrayList();
    public float l = Float.MAX_VALUE;

    public gb4(hb4 hb4Var, cb4 cb4Var, long j) {
        this.q = hb4Var;
        this.a = cb4Var;
        this.p = j;
        this.f = j;
        this.c = j;
        b(cb4Var, j);
    }

    public final void a(long j) {
        long j2 = this.f;
        if (j2 >= 0 && !this.h) {
            this.d = (j - j2) + this.d;
            this.e = Math.max(0L, Math.min(j, this.q.f + 15000) - this.f) + this.e;
            this.f = j;
        }
    }

    public final void b(cb4 cb4Var, long j) {
        float f = cb4Var.g;
        float f2 = cb4Var.f;
        float f3 = this.m;
        if (f3 > 0.0f && (f2 > this.o || f < this.n)) {
            if (j - this.p >= 300) {
                this.i.add(new float[]{this.l, f3});
            }
            this.l = Float.MAX_VALUE;
            this.m = 0.0f;
            this.p = j;
        }
        float f4 = this.l;
        this.n = f2;
        this.l = Math.min(f4, f2);
        float f5 = this.m;
        this.o = f;
        this.m = Math.max(f5, f);
        this.j = cb4Var.h;
        this.k = cb4Var.i;
    }
}
