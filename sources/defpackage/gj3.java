package defpackage;
public final class gj3 extends ij3 implements Comparable {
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

    public gj3(int i, rmc rmcVar, int i2, fj3 fj3Var, int i3, String str, String str2) {
        super(i, rmcVar, i2);
        boolean z;
        boolean z2;
        zq9 zq9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = dg9.c(i3, false);
        int i6 = this.d.e;
        int i7 = fj3Var.C;
        zq9 zq9Var2 = fj3Var.y;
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
            zq9Var = b16.u(str2);
        } else if (zq9Var2.isEmpty()) {
            zq9Var = b16.u("");
        } else {
            zq9Var = zq9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < zq9Var.d) {
                i4 = kj3.g(this.d, (String) zq9Var.get(i9), fj3Var.D);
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
            i5 = fj3Var.A;
        }
        int i10 = this.d.f;
        ua8 ua8Var = kj3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        ix4 ix4Var = this.d;
        if ((ix4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = kj3.f(ix4Var, fj3Var.z);
        this.x = f;
        if (kj3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = kj3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!zq9Var2.isEmpty() || bitCount <= 0) && ((!zq9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !fj3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (dg9.c(i3, fj3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(ij3 ij3Var) {
        gj3 gj3Var = (gj3) ij3Var;
        return false;
    }

    @Override
    public final int compareTo(gj3 gj3Var) {
        iu2 d = iu2.a.d(this.f, gj3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(gj3Var.r);
        uy7 uy7Var = uy7.b;
        uy7 uy7Var2 = uy7.c;
        iu2 c = d.c(valueOf, valueOf2, uy7Var2);
        int i = gj3Var.s;
        int i2 = this.s;
        iu2 a = c.a(i2, i);
        int i3 = gj3Var.w;
        int i4 = this.w;
        iu2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(gj3Var.x), uy7Var2).d(this.h, gj3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(gj3Var.n);
        if (i2 != 0) {
            uy7Var = uy7Var2;
        }
        iu2 a2 = d2.c(valueOf3, valueOf4, uy7Var).a(this.y, gj3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, gj3Var.H);
        }
        return a2.f();
    }
}
