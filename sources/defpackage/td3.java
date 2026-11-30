package defpackage;
public final class td3 extends vd3 implements Comparable {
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

    public td3(int i, r5c r5cVar, int i2, sd3 sd3Var, int i3, String str, String str2) {
        super(i, r5cVar, i2);
        boolean z;
        boolean z2;
        yc9 yc9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = uv6.c(i3, false);
        int i6 = this.d.e;
        int i7 = sd3Var.C;
        yc9 yc9Var2 = sd3Var.y;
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
            yc9Var = sq5.u(str2);
        } else if (yc9Var2.isEmpty()) {
            yc9Var = sq5.u("");
        } else {
            yc9Var = yc9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < yc9Var.d) {
                i4 = xd3.g(this.d, (String) yc9Var.get(i9), sd3Var.D);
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
            i5 = sd3Var.A;
        }
        int i10 = this.d.f;
        hx7 hx7Var = xd3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        np4 np4Var = this.d;
        if ((np4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = xd3.f(np4Var, sd3Var.z);
        this.x = f;
        if (xd3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = xd3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!yc9Var2.isEmpty() || bitCount <= 0) && ((!yc9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !sd3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (uv6.c(i3, sd3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(vd3 vd3Var) {
        td3 td3Var = (td3) vd3Var;
        return false;
    }

    @Override
    public final int compareTo(td3 td3Var) {
        zp2 c = zp2.a.c(this.f, td3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(td3Var.r);
        cn7 cn7Var = cn7.b;
        cn7 cn7Var2 = cn7.c;
        zp2 b = c.b(valueOf, valueOf2, cn7Var2);
        int i = td3Var.s;
        int i2 = this.s;
        zp2 a = b.a(i2, i);
        int i3 = td3Var.w;
        int i4 = this.w;
        zp2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(td3Var.x), cn7Var2).c(this.h, td3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(td3Var.n);
        if (i2 != 0) {
            cn7Var = cn7Var2;
        }
        zp2 a2 = c2.b(valueOf3, valueOf4, cn7Var).a(this.y, td3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, td3Var.E);
        }
        return a2.e();
    }
}
