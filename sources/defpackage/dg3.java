package defpackage;
public final class dg3 extends fg3 implements Comparable {
    public final boolean H;
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public dg3(int i, a0f a0fVar, int i2, cg3 cg3Var, int i3, String str, String str2) {
        super(i, a0fVar, i2);
        boolean z;
        boolean z2;
        gj9 gj9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = y69.c(i3, false);
        int i6 = this.d.e;
        int i7 = cg3Var.C;
        gj9 gj9Var2 = cg3Var.y;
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
            gj9Var = fv5.u(str2);
        } else if (gj9Var2.isEmpty()) {
            gj9Var = fv5.u("");
        } else {
            gj9Var = gj9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < gj9Var.d) {
                i4 = hg3.g(this.d, (String) gj9Var.get(i9), cg3Var.D);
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
            i5 = cg3Var.A;
        }
        int i10 = this.d.f;
        q48 q48Var = hg3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        et4 et4Var = this.d;
        if ((et4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = hg3.f(et4Var, cg3Var.z);
        this.x = f;
        if (hg3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = hg3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!gj9Var2.isEmpty() || bitCount <= 0) && ((!gj9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !cg3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (y69.c(i3, cg3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(fg3 fg3Var) {
        dg3 dg3Var = (dg3) fg3Var;
        return false;
    }

    @Override
    public final int compareTo(dg3 dg3Var) {
        mr2 d = mr2.a.d(this.f, dg3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(dg3Var.r);
        qs7 qs7Var = qs7.b;
        qs7 qs7Var2 = qs7.c;
        mr2 c = d.c(valueOf, valueOf2, qs7Var2);
        int i = dg3Var.s;
        int i2 = this.s;
        mr2 a = c.a(i2, i);
        int i3 = dg3Var.w;
        int i4 = this.w;
        mr2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(dg3Var.x), qs7Var2).d(this.h, dg3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(dg3Var.n);
        if (i2 != 0) {
            qs7Var = qs7Var2;
        }
        mr2 a2 = d2.c(valueOf3, valueOf4, qs7Var).a(this.y, dg3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, dg3Var.H);
        }
        return a2.f();
    }
}
