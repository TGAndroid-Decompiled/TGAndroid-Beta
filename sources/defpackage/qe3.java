package defpackage;
public final class qe3 extends se3 implements Comparable {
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

    public qe3(int i, u4c u4cVar, int i2, pe3 pe3Var, int i3, String str, String str2) {
        super(i, u4cVar, i2);
        boolean z;
        boolean z2;
        bc9 bc9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = ow6.c(i3, false);
        int i6 = this.d.e;
        int i7 = pe3Var.C;
        bc9 bc9Var2 = pe3Var.y;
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
            bc9Var = kq5.u(str2);
        } else if (bc9Var2.isEmpty()) {
            bc9Var = kq5.u("");
        } else {
            bc9Var = bc9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < bc9Var.d) {
                i4 = ue3.g(this.d, (String) bc9Var.get(i9), pe3Var.D);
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
            i5 = pe3Var.A;
        }
        int i10 = this.d.f;
        jw7 jw7Var = ue3.l;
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
        int f = ue3.f(np4Var, pe3Var.z);
        this.x = f;
        if (ue3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = ue3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!bc9Var2.isEmpty() || bitCount <= 0) && ((!bc9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !pe3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (ow6.c(i3, pe3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(se3 se3Var) {
        qe3 qe3Var = (qe3) se3Var;
        return false;
    }

    @Override
    public final int compareTo(qe3 qe3Var) {
        vq2 c = vq2.a.c(this.f, qe3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(qe3Var.r);
        vm7 vm7Var = vm7.b;
        vm7 vm7Var2 = vm7.c;
        vq2 b = c.b(valueOf, valueOf2, vm7Var2);
        int i = qe3Var.s;
        int i2 = this.s;
        vq2 a = b.a(i2, i);
        int i3 = qe3Var.w;
        int i4 = this.w;
        vq2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(qe3Var.x), vm7Var2).c(this.h, qe3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(qe3Var.n);
        if (i2 != 0) {
            vm7Var = vm7Var2;
        }
        vq2 a2 = c2.b(valueOf3, valueOf4, vm7Var).a(this.y, qe3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, qe3Var.E);
        }
        return a2.e();
    }
}
