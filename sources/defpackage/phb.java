package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class phb implements w94 {
    public final uhb a;
    public final qq4 b;
    public final ArrayList c;
    public m8f f;
    public y94 g;
    public ts5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = pjf.b;
    public final h48 d = new h48();

    public phb(uhb uhbVar, qq4 qq4Var) {
        qq4 qq4Var2;
        this.a = uhbVar;
        if (qq4Var != null) {
            pq4 a = qq4Var.a();
            a.s = rj7.n("application/x-media3-cues");
            a.k = qq4Var.t;
            a.T = uhbVar.b1();
            qq4Var2 = new qq4(a);
        } else {
            qq4Var2 = null;
        }
        this.b = qq4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = pjf.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.x94 r20, defpackage.d31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phb.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        byte b = this.j;
        byte b2 = 1;
        if (b != 0 && b != 5) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        this.g = y94Var;
        m8f D1 = y94Var.D1(0, 3);
        this.f = D1;
        qq4 qq4Var = this.b;
        if (qq4Var != null) {
            D1.g(qq4Var);
            y94Var.O0();
            ts5 ts5Var = new ts5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ts5Var;
            y94Var.S1(ts5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(ohb ohbVar) {
        this.f.getClass();
        byte[] bArr = ohbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        h48 h48Var = this.d;
        h48Var.L(length2, bArr);
        this.f.e(length, h48Var);
        this.f.a(ohbVar.a, 1, length, 0, null);
    }

    @Override
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override
    public final w94 a() {
        return this;
    }
}
