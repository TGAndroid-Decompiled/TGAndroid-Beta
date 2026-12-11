package defpackage;
public final class qf3 extends sf3 implements Comparable {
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

    public qf3(int i, z9c z9cVar, int i2, pf3 pf3Var, int i3, String str, String str2) {
        super(i, z9cVar, i2);
        boolean z;
        boolean z2;
        dh9 dh9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = xz6.c(i3, false);
        int i6 = this.d.e;
        int i7 = pf3Var.C;
        dh9 dh9Var2 = pf3Var.y;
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
            dh9Var = bu5.u(str2);
        } else if (dh9Var2.isEmpty()) {
            dh9Var = bu5.u("");
        } else {
            dh9Var = dh9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < dh9Var.d) {
                i4 = uf3.g(this.d, (String) dh9Var.get(i9), pf3Var.D);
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
            i5 = pf3Var.A;
        }
        int i10 = this.d.f;
        l18 l18Var = uf3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        sr4 sr4Var = this.d;
        if ((sr4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = z3;
        int f = uf3.f(sr4Var, pf3Var.z);
        this.x = f;
        if (uf3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = uf3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!dh9Var2.isEmpty() || bitCount <= 0) && ((!dh9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !pf3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (xz6.c(i3, pf3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(sf3 sf3Var) {
        qf3 qf3Var = (qf3) sf3Var;
        return false;
    }

    @Override
    public final int compareTo(qf3 qf3Var) {
        or2 c = or2.a.c(this.f, qf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(qf3Var.r);
        eq7 eq7Var = eq7.b;
        eq7 eq7Var2 = eq7.c;
        or2 b = c.b(valueOf, valueOf2, eq7Var2);
        int i = qf3Var.s;
        int i2 = this.s;
        or2 a = b.a(i2, i);
        int i3 = qf3Var.w;
        int i4 = this.w;
        or2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(qf3Var.x), eq7Var2).c(this.h, qf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(qf3Var.n);
        if (i2 != 0) {
            eq7Var = eq7Var2;
        }
        or2 a2 = c2.b(valueOf3, valueOf4, eq7Var).a(this.y, qf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, qf3Var.E);
        }
        return a2.e();
    }
}
