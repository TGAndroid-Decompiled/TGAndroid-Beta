package defpackage;
public final class rf3 extends tf3 implements Comparable {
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

    public rf3(int i, fac facVar, int i2, qf3 qf3Var, int i3, String str, String str2) {
        super(i, facVar, i2);
        boolean z;
        boolean z2;
        mh9 mh9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = j07.c(i3, false);
        int i6 = this.d.e;
        int i7 = qf3Var.C;
        mh9 mh9Var2 = qf3Var.y;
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
            mh9Var = cu5.u(str2);
        } else if (mh9Var2.isEmpty()) {
            mh9Var = cu5.u("");
        } else {
            mh9Var = mh9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < mh9Var.d) {
                i4 = vf3.g(this.d, (String) mh9Var.get(i9), qf3Var.D);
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
            i5 = qf3Var.A;
        }
        int i10 = this.d.f;
        w18 w18Var = vf3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        ur4 ur4Var = this.d;
        if ((ur4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = vf3.f(ur4Var, qf3Var.z);
        this.x = f;
        if (vf3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = vf3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!mh9Var2.isEmpty() || bitCount <= 0) && ((!mh9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !qf3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (j07.c(i3, qf3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(tf3 tf3Var) {
        rf3 rf3Var = (rf3) tf3Var;
        return false;
    }

    @Override
    public final int compareTo(rf3 rf3Var) {
        pr2 c = pr2.a.c(this.f, rf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(rf3Var.r);
        rq7 rq7Var = rq7.b;
        rq7 rq7Var2 = rq7.c;
        pr2 b = c.b(valueOf, valueOf2, rq7Var2);
        int i = rf3Var.s;
        int i2 = this.s;
        pr2 a = b.a(i2, i);
        int i3 = rf3Var.w;
        int i4 = this.w;
        pr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(rf3Var.x), rq7Var2).c(this.h, rf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(rf3Var.n);
        if (i2 != 0) {
            rq7Var = rq7Var2;
        }
        pr2 a2 = c2.b(valueOf3, valueOf4, rq7Var).a(this.y, rf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, rf3Var.E);
        }
        return a2.e();
    }
}
