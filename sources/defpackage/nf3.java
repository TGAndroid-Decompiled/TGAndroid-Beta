package defpackage;
public final class nf3 extends pf3 implements Comparable {
    public final boolean E;
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public nf3(int i, l9c l9cVar, int i2, mf3 mf3Var, int i3, String str, String str2) {
        super(i, l9cVar, i2);
        boolean z;
        boolean z2;
        ig9 ig9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = ez6.c(i3, false);
        int i6 = this.d.e;
        int i7 = mf3Var.C;
        ig9 ig9Var2 = mf3Var.y;
        int i8 = i6 & (~i7);
        if ((i8 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if ((i8 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n = z2;
        if (str2 != null) {
            ig9Var = ys5.u(str2);
        } else if (ig9Var2.isEmpty()) {
            ig9Var = ys5.u("");
        } else {
            ig9Var = ig9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < ig9Var.d) {
                i4 = rf3.g(this.d, (String) ig9Var.get(i9), mf3Var.D);
                if (i4 > 0) {
                    break;
                }
                i9++;
            } else {
                i4 = 0;
                i9 = Integer.MAX_VALUE;
                break;
            }
        }
        this.r = i9;
        this.s = i4;
        if (str2 != null) {
            i5 = 1088;
        } else {
            i5 = mf3Var.A;
        }
        int i10 = this.d.f;
        r08 r08Var = rf3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        or4 or4Var = this.d;
        if ((or4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = rf3.f(or4Var, mf3Var.z);
        this.x = f;
        if (rf3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = rf3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!ig9Var2.isEmpty() || bitCount <= 0) && ((!ig9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !mf3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (ez6.c(i3, mf3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(pf3 pf3Var) {
        nf3 nf3Var = (nf3) pf3Var;
        return false;
    }

    @Override
    public final int compareTo(nf3 nf3Var) {
        kr2 c = kr2.a.c(this.f, nf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(nf3Var.r);
        jp7 jp7Var = jp7.b;
        jp7 jp7Var2 = jp7.c;
        kr2 b = c.b(valueOf, valueOf2, jp7Var2);
        int i = nf3Var.s;
        int i2 = this.s;
        kr2 a = b.a(i2, i);
        int i3 = nf3Var.w;
        int i4 = this.w;
        kr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(nf3Var.x), jp7Var2).c(this.h, nf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(nf3Var.n);
        if (i2 != 0) {
            jp7Var = jp7Var2;
        }
        kr2 a2 = c2.b(valueOf3, valueOf4, jp7Var).a(this.y, nf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, nf3Var.E);
        }
        return a2.e();
    }
}
