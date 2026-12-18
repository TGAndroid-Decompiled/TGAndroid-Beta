package defpackage;
public final class bi3 extends di3 implements Comparable {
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

    public bi3(int i, nkc nkcVar, int i2, ai3 ai3Var, int i3, String str, String str2) {
        super(i, nkcVar, i2);
        boolean z;
        boolean z2;
        hp9 hp9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = le9.d(i3, false);
        int i6 = this.d.e;
        int i7 = ai3Var.C;
        hp9 hp9Var2 = ai3Var.y;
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
            hp9Var = uz5.u(str2);
        } else if (hp9Var2.isEmpty()) {
            hp9Var = uz5.u("");
        } else {
            hp9Var = hp9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < hp9Var.d) {
                i4 = fi3.g(this.d, (String) hp9Var.get(i9), ai3Var.D);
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
            i5 = ai3Var.A;
        }
        int i10 = this.d.f;
        f98 f98Var = fi3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        ew4 ew4Var = this.d;
        if ((ew4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = fi3.f(ew4Var, ai3Var.z);
        this.x = f;
        if (fi3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = fi3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!hp9Var2.isEmpty() || bitCount <= 0) && ((!hp9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !ai3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (le9.d(i3, ai3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(di3 di3Var) {
        bi3 bi3Var = (bi3) di3Var;
        return false;
    }

    @Override
    public final int compareTo(bi3 bi3Var) {
        ft2 d = ft2.a.d(this.f, bi3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(bi3Var.r);
        jx7 jx7Var = jx7.b;
        jx7 jx7Var2 = jx7.c;
        ft2 c = d.c(valueOf, valueOf2, jx7Var2);
        int i = bi3Var.s;
        int i2 = this.s;
        ft2 a = c.a(i2, i);
        int i3 = bi3Var.w;
        int i4 = this.w;
        ft2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(bi3Var.x), jx7Var2).d(this.h, bi3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(bi3Var.n);
        if (i2 != 0) {
            jx7Var = jx7Var2;
        }
        ft2 a2 = d2.c(valueOf3, valueOf4, jx7Var).a(this.y, bi3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, bi3Var.H);
        }
        return a2.f();
    }
}
