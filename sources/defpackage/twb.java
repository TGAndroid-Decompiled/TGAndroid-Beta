package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class twb implements pe4 {
    public final ywb a;
    public final ew4 b;
    public final ArrayList c;
    public rkc f;
    public re4 g;
    public s06 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ovc.b;
    public final jd8 d = new jd8();

    public twb(ywb ywbVar, ew4 ew4Var) {
        ew4 ew4Var2;
        this.a = ywbVar;
        if (ew4Var != null) {
            dw4 a = ew4Var.a();
            a.s = ns7.n("application/x-media3-cues");
            a.k = ew4Var.t;
            a.T = ywbVar.r();
            ew4Var2 = new ew4(a);
        } else {
            ew4Var2 = null;
        }
        this.b = ew4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ovc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.qe4 r20, defpackage.w31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.twb.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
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
        nif.q(z);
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        this.g = re4Var;
        rkc I1 = re4Var.I1(0, 3);
        this.f = I1;
        ew4 ew4Var = this.b;
        if (ew4Var != null) {
            I1.g(ew4Var);
            re4Var.E0();
            s06 s06Var = new s06(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = s06Var;
            re4Var.S1(s06Var);
        }
        this.j = (byte) 1;
    }

    public final void g(swb swbVar) {
        this.f.getClass();
        byte[] bArr = swbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        jd8 jd8Var = this.d;
        jd8Var.L(length2, bArr);
        this.f.e(length, jd8Var);
        this.f.a(swbVar.a, 1, length, 0, null);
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
    public final pe4 a() {
        return this;
    }
}
