package defpackage;
public final class oe3 extends qe3 implements Comparable {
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

    public oe3(int i, y6c y6cVar, int i2, ne3 ne3Var, int i3, String str, String str2) {
        super(i, y6cVar, i2);
        boolean z;
        boolean z2;
        de9 de9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = rw6.c(i3, false);
        int i6 = this.d.e;
        int i7 = ne3Var.C;
        de9 de9Var2 = ne3Var.y;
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
            de9Var = or5.u(str2);
        } else if (de9Var2.isEmpty()) {
            de9Var = or5.u("");
        } else {
            de9Var = de9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < de9Var.d) {
                i4 = se3.g(this.d, (String) de9Var.get(i9), ne3Var.D);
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
            i5 = ne3Var.A;
        }
        int i10 = this.d.f;
        my7 my7Var = se3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        jq4 jq4Var = this.d;
        if ((jq4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = se3.f(jq4Var, ne3Var.z);
        this.x = f;
        if (se3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = se3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!de9Var2.isEmpty() || bitCount <= 0) && ((!de9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !ne3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (rw6.c(i3, ne3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(qe3 qe3Var) {
        oe3 oe3Var = (oe3) qe3Var;
        return false;
    }

    @Override
    public final int compareTo(oe3 oe3Var) {
        sq2 c = sq2.a.c(this.f, oe3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(oe3Var.r);
        co7 co7Var = co7.b;
        co7 co7Var2 = co7.c;
        sq2 b = c.b(valueOf, valueOf2, co7Var2);
        int i = oe3Var.s;
        int i2 = this.s;
        sq2 a = b.a(i2, i);
        int i3 = oe3Var.w;
        int i4 = this.w;
        sq2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(oe3Var.x), co7Var2).c(this.h, oe3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(oe3Var.n);
        if (i2 != 0) {
            co7Var = co7Var2;
        }
        sq2 a2 = c2.b(valueOf3, valueOf4, co7Var).a(this.y, oe3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, oe3Var.E);
        }
        return a2.e();
    }
}
