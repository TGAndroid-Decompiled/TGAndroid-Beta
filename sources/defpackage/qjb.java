package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class qjb implements k94 {
    public final vjb a;
    public final jq4 b;
    public final ArrayList c;
    public c7c f;
    public m94 g;
    public ks5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = mhc.b;
    public final n28 d = new n28();

    public qjb(vjb vjbVar, jq4 jq4Var) {
        jq4 jq4Var2;
        this.a = vjbVar;
        if (jq4Var != null) {
            iq4 a = jq4Var.a();
            a.s = pj7.n("application/x-media3-cues");
            a.k = jq4Var.t;
            a.T = vjbVar.L();
            jq4Var2 = new jq4(a);
        } else {
            jq4Var2 = null;
        }
        this.b = jq4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = mhc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.l94 r20, defpackage.h21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qjb.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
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
        y1f.p(z);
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
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        this.g = m94Var;
        c7c c0 = m94Var.c0(0, 3);
        this.f = c0;
        jq4 jq4Var = this.b;
        if (jq4Var != null) {
            c0.g(jq4Var);
            m94Var.B();
            ks5 ks5Var = new ks5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ks5Var;
            m94Var.f0(ks5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(pjb pjbVar) {
        this.f.getClass();
        byte[] bArr = pjbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        n28 n28Var = this.d;
        n28Var.L(length2, bArr);
        this.f.e(length, n28Var);
        this.f.a(pjbVar.a, 1, length, 0, null);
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
    public final k94 a() {
        return this;
    }
}
