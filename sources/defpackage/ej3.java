package defpackage;
public final class ej3 extends gj3 implements Comparable {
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

    public ej3(int i, hlc hlcVar, int i2, dj3 dj3Var, int i3, String str, String str2) {
        super(i, hlcVar, i2);
        boolean z;
        boolean z2;
        zp9 zp9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = hd9.c(i3, false);
        int i6 = this.d.e;
        int i7 = dj3Var.C;
        zp9 zp9Var2 = dj3Var.y;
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
            zp9Var = x06.u(str2);
        } else if (zp9Var2.isEmpty()) {
            zp9Var = x06.u("");
        } else {
            zp9Var = zp9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < zp9Var.d) {
                i4 = ij3.g(this.d, (String) zp9Var.get(i9), dj3Var.D);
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
            i5 = dj3Var.A;
        }
        int i10 = this.d.f;
        x98 x98Var = ij3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        gx4 gx4Var = this.d;
        if ((gx4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = ij3.f(gx4Var, dj3Var.z);
        this.x = f;
        if (ij3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = ij3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!zp9Var2.isEmpty() || bitCount <= 0) && ((!zp9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !dj3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (hd9.c(i3, dj3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(gj3 gj3Var) {
        ej3 ej3Var = (ej3) gj3Var;
        return false;
    }

    @Override
    public final int compareTo(ej3 ej3Var) {
        gu2 d = gu2.a.d(this.f, ej3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(ej3Var.r);
        gy7 gy7Var = gy7.b;
        gy7 gy7Var2 = gy7.c;
        gu2 c = d.c(valueOf, valueOf2, gy7Var2);
        int i = ej3Var.s;
        int i2 = this.s;
        gu2 a = c.a(i2, i);
        int i3 = ej3Var.w;
        int i4 = this.w;
        gu2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(ej3Var.x), gy7Var2).d(this.h, ej3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(ej3Var.n);
        if (i2 != 0) {
            gy7Var = gy7Var2;
        }
        gu2 a2 = d2.c(valueOf3, valueOf4, gy7Var).a(this.y, ej3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, ej3Var.H);
        }
        return a2.f();
    }
}
