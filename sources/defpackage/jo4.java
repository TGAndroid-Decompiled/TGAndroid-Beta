package defpackage;

import java.util.List;
public final class jo4 implements p84 {
    public final i18 a = new i18(4);
    public final i18 b = new i18(9);
    public final i18 c = new i18(11);
    public final i18 d = new i18();
    public final ey9 e;
    public r84 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public z30 o;
    public gkc p;

    public jo4() {
        ?? o23Var = new o23(new cp3());
        o23Var.b = -9223372036854775807L;
        o23Var.c = new long[0];
        o23Var.d = new long[0];
        this.e = o23Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.q84 r34, defpackage.w11 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo4.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        i18 i18Var = this.a;
        ob3 ob3Var = (ob3) q84Var;
        ob3Var.d(i18Var.a, 0, 3, false);
        i18Var.N(0);
        if (i18Var.D() == 4607062) {
            ob3Var.d(i18Var.a, 0, 2, false);
            i18Var.N(0);
            if ((i18Var.H() & 250) == 0) {
                ob3Var.d(i18Var.a, 0, 4, false);
                i18Var.N(0);
                int m = i18Var.m();
                ob3Var.f = 0;
                ob3Var.a(m, false);
                ob3Var.d(i18Var.a, 0, 4, false);
                i18Var.N(0);
                if (i18Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.f = r84Var;
    }

    public final i18 g(ob3 ob3Var) {
        int i = this.l;
        i18 i18Var = this.d;
        byte[] bArr = i18Var.a;
        if (i > bArr.length) {
            i18Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            i18Var.N(0);
        }
        i18Var.M(this.l);
        ob3Var.c(i18Var.a, 0, this.l, false);
        return i18Var;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
