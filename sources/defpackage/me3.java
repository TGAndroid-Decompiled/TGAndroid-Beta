package defpackage;
public final class me3 extends oe3 implements Comparable {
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

    public me3(int i, i8f i8fVar, int i2, le3 le3Var, int i3, String str, String str2) {
        super(i, i8fVar, i2);
        boolean z;
        boolean z2;
        wd9 wd9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = dd8.c(i3, false);
        int i6 = this.d.e;
        int i7 = le3Var.C;
        wd9 wd9Var2 = le3Var.y;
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
            wd9Var = vr5.u(str2);
        } else if (wd9Var2.isEmpty()) {
            wd9Var = vr5.u("");
        } else {
            wd9Var = wd9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < wd9Var.d) {
                i4 = qe3.g(this.d, (String) wd9Var.get(i9), le3Var.D);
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
            i5 = le3Var.A;
        }
        int i10 = this.d.f;
        g08 g08Var = qe3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        qq4 qq4Var = this.d;
        if ((qq4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = qe3.f(qq4Var, le3Var.z);
        this.x = f;
        if (qe3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = qe3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!wd9Var2.isEmpty() || bitCount <= 0) && ((!wd9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !le3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (dd8.c(i3, le3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(oe3 oe3Var) {
        me3 me3Var = (me3) oe3Var;
        return false;
    }

    @Override
    public final int compareTo(me3 me3Var) {
        wp2 d = wp2.a.d(this.f, me3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(me3Var.r);
        ko7 ko7Var = ko7.b;
        ko7 ko7Var2 = ko7.c;
        wp2 c = d.c(valueOf, valueOf2, ko7Var2);
        int i = me3Var.s;
        int i2 = this.s;
        wp2 a = c.a(i2, i);
        int i3 = me3Var.w;
        int i4 = this.w;
        wp2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(me3Var.x), ko7Var2).d(this.h, me3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(me3Var.n);
        if (i2 != 0) {
            ko7Var = ko7Var2;
        }
        wp2 a2 = d2.c(valueOf3, valueOf4, ko7Var).a(this.y, me3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, me3Var.H);
        }
        return a2.f();
    }
}
