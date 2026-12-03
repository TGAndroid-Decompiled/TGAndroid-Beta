package defpackage;
public final class if3 extends kf3 implements Comparable {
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

    public if3(int i, r7c r7cVar, int i2, hf3 hf3Var, int i3, String str, String str2) {
        super(i, r7cVar, i2);
        boolean z;
        boolean z2;
        te9 te9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = x07.c(i3, false);
        int i6 = this.d.e;
        int i7 = hf3Var.C;
        te9 te9Var2 = hf3Var.y;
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
            te9Var = ks5.u(str2);
        } else if (te9Var2.isEmpty()) {
            te9Var = ks5.u("");
        } else {
            te9Var = te9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < te9Var.d) {
                i4 = mf3.g(this.d, (String) te9Var.get(i9), hf3Var.D);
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
            i5 = hf3Var.A;
        }
        int i10 = this.d.f;
        cz7 cz7Var = mf3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        er4 er4Var = this.d;
        if ((er4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = mf3.f(er4Var, hf3Var.z);
        this.x = f;
        if (mf3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = mf3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!te9Var2.isEmpty() || bitCount <= 0) && ((!te9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !hf3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (x07.c(i3, hf3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(kf3 kf3Var) {
        if3 if3Var = (if3) kf3Var;
        return false;
    }

    @Override
    public final int compareTo(if3 if3Var) {
        gr2 c = gr2.a.c(this.f, if3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(if3Var.r);
        so7 so7Var = so7.b;
        so7 so7Var2 = so7.c;
        gr2 b = c.b(valueOf, valueOf2, so7Var2);
        int i = if3Var.s;
        int i2 = this.s;
        gr2 a = b.a(i2, i);
        int i3 = if3Var.w;
        int i4 = this.w;
        gr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(if3Var.x), so7Var2).c(this.h, if3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(if3Var.n);
        if (i2 != 0) {
            so7Var = so7Var2;
        }
        gr2 a2 = c2.b(valueOf3, valueOf4, so7Var).a(this.y, if3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, if3Var.E);
        }
        return a2.e();
    }
}
