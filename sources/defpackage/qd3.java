package defpackage;
public final class qd3 extends sd3 implements Comparable {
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

    public qd3(int i, k4c k4cVar, int i2, pd3 pd3Var, int i3, String str, String str2) {
        super(i, k4cVar, i2);
        boolean z;
        boolean z2;
        rb9 rb9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = uv6.c(i3, false);
        int i6 = this.d.e;
        int i7 = pd3Var.C;
        rb9 rb9Var2 = pd3Var.y;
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
            rb9Var = op5.u(str2);
        } else if (rb9Var2.isEmpty()) {
            rb9Var = op5.u("");
        } else {
            rb9Var = rb9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < rb9Var.d) {
                i4 = ud3.g(this.d, (String) rb9Var.get(i9), pd3Var.D);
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
            i5 = pd3Var.A;
        }
        int i10 = this.d.f;
        aw7 aw7Var = ud3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        ip4 ip4Var = this.d;
        if ((ip4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = ud3.f(ip4Var, pd3Var.z);
        this.x = f;
        if (ud3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = ud3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!rb9Var2.isEmpty() || bitCount <= 0) && ((!rb9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !pd3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (uv6.c(i3, pd3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(sd3 sd3Var) {
        qd3 qd3Var = (qd3) sd3Var;
        return false;
    }

    @Override
    public final int compareTo(qd3 qd3Var) {
        yp2 c = yp2.a.c(this.f, qd3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(qd3Var.r);
        am7 am7Var = am7.b;
        am7 am7Var2 = am7.c;
        yp2 b = c.b(valueOf, valueOf2, am7Var2);
        int i = qd3Var.s;
        int i2 = this.s;
        yp2 a = b.a(i2, i);
        int i3 = qd3Var.w;
        int i4 = this.w;
        yp2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(qd3Var.x), am7Var2).c(this.h, qd3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(qd3Var.n);
        if (i2 != 0) {
            am7Var = am7Var2;
        }
        yp2 a2 = c2.b(valueOf3, valueOf4, am7Var).a(this.y, qd3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, qd3Var.E);
        }
        return a2.e();
    }
}
