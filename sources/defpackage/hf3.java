package defpackage;
public final class hf3 extends jf3 implements Comparable {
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

    public hf3(int i, q7c q7cVar, int i2, gf3 gf3Var, int i3, String str, String str2) {
        super(i, q7cVar, i2);
        boolean z;
        boolean z2;
        se9 se9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = my6.c(i3, false);
        int i6 = this.d.e;
        int i7 = gf3Var.C;
        se9 se9Var2 = gf3Var.y;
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
            se9Var = is5.u(str2);
        } else if (se9Var2.isEmpty()) {
            se9Var = is5.u("");
        } else {
            se9Var = se9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < se9Var.d) {
                i4 = lf3.g(this.d, (String) se9Var.get(i9), gf3Var.D);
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
            i5 = gf3Var.A;
        }
        int i10 = this.d.f;
        bz7 bz7Var = lf3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        cr4 cr4Var = this.d;
        if ((cr4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = lf3.f(cr4Var, gf3Var.z);
        this.x = f;
        if (lf3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = lf3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!se9Var2.isEmpty() || bitCount <= 0) && ((!se9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !gf3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (my6.c(i3, gf3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(jf3 jf3Var) {
        hf3 hf3Var = (hf3) jf3Var;
        return false;
    }

    @Override
    public final int compareTo(hf3 hf3Var) {
        fr2 c = fr2.a.c(this.f, hf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(hf3Var.r);
        ro7 ro7Var = ro7.b;
        ro7 ro7Var2 = ro7.c;
        fr2 b = c.b(valueOf, valueOf2, ro7Var2);
        int i = hf3Var.s;
        int i2 = this.s;
        fr2 a = b.a(i2, i);
        int i3 = hf3Var.w;
        int i4 = this.w;
        fr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(hf3Var.x), ro7Var2).c(this.h, hf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(hf3Var.n);
        if (i2 != 0) {
            ro7Var = ro7Var2;
        }
        fr2 a2 = c2.b(valueOf3, valueOf4, ro7Var).a(this.y, hf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, hf3Var.E);
        }
        return a2.e();
    }
}
