package defpackage;
public final class cg3 extends eg3 implements Comparable {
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

    public cg3(int i, wwe wweVar, int i2, bg3 bg3Var, int i3, String str, String str2) {
        super(i, wweVar, i2);
        boolean z;
        boolean z2;
        oh9 oh9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = g59.c(i3, false);
        int i6 = this.d.e;
        int i7 = bg3Var.C;
        oh9 oh9Var2 = bg3Var.y;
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
            oh9Var = dv5.u(str2);
        } else if (oh9Var2.isEmpty()) {
            oh9Var = dv5.u("");
        } else {
            oh9Var = oh9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < oh9Var.d) {
                i4 = gg3.g(this.d, (String) oh9Var.get(i9), bg3Var.D);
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
            i5 = bg3Var.A;
        }
        int i10 = this.d.f;
        z28 z28Var = gg3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        dt4 dt4Var = this.d;
        if ((dt4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = gg3.f(dt4Var, bg3Var.z);
        this.x = f;
        if (gg3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = gg3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!oh9Var2.isEmpty() || bitCount <= 0) && ((!oh9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !bg3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (g59.c(i3, bg3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(eg3 eg3Var) {
        cg3 cg3Var = (cg3) eg3Var;
        return false;
    }

    @Override
    public final int compareTo(cg3 cg3Var) {
        lr2 d = lr2.a.d(this.f, cg3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(cg3Var.r);
        lr7 lr7Var = lr7.b;
        lr7 lr7Var2 = lr7.c;
        lr2 c = d.c(valueOf, valueOf2, lr7Var2);
        int i = cg3Var.s;
        int i2 = this.s;
        lr2 a = c.a(i2, i);
        int i3 = cg3Var.w;
        int i4 = this.w;
        lr2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(cg3Var.x), lr7Var2).d(this.h, cg3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(cg3Var.n);
        if (i2 != 0) {
            lr7Var = lr7Var2;
        }
        lr2 a2 = d2.c(valueOf3, valueOf4, lr7Var).a(this.y, cg3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, cg3Var.H);
        }
        return a2.f();
    }
}
