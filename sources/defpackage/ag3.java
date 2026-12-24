package defpackage;
public final class ag3 extends cg3 implements Comparable {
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

    public ag3(int i, sec secVar, int i2, zf3 zf3Var, int i3, String str, String str2) {
        super(i, secVar, i2);
        boolean z;
        boolean z2;
        gk9 gk9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = j47.c(i3, false);
        int i6 = this.d.e;
        int i7 = zf3Var.C;
        gk9 gk9Var2 = zf3Var.y;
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
            gk9Var = lv5.u(str2);
        } else if (gk9Var2.isEmpty()) {
            gk9Var = lv5.u("");
        } else {
            gk9Var = gk9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < gk9Var.d) {
                i4 = eg3.g(this.d, (String) gk9Var.get(i9), zf3Var.D);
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
            i5 = zf3Var.A;
        }
        int i10 = this.d.f;
        h48 h48Var = eg3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        is4 is4Var = this.d;
        if ((is4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = eg3.f(is4Var, zf3Var.z);
        this.x = f;
        if (eg3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = eg3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!gk9Var2.isEmpty() || bitCount <= 0) && ((!gk9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !zf3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (j47.c(i3, zf3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(cg3 cg3Var) {
        ag3 ag3Var = (ag3) cg3Var;
        return false;
    }

    @Override
    public final int compareTo(ag3 ag3Var) {
        yr2 c = yr2.a.c(this.f, ag3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(ag3Var.r);
        is7 is7Var = is7.b;
        is7 is7Var2 = is7.c;
        yr2 b = c.b(valueOf, valueOf2, is7Var2);
        int i = ag3Var.s;
        int i2 = this.s;
        yr2 a = b.a(i2, i);
        int i3 = ag3Var.w;
        int i4 = this.w;
        yr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(ag3Var.x), is7Var2).c(this.h, ag3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(ag3Var.n);
        if (i2 != 0) {
            is7Var = is7Var2;
        }
        yr2 a2 = c2.b(valueOf3, valueOf4, is7Var).a(this.y, ag3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, ag3Var.E);
        }
        return a2.e();
    }
}
