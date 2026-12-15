package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class rob implements cb4 {
    public final wob a;
    public final is4 b;
    public final ArrayList c;
    public fcc f;
    public eb4 g;
    public vv5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = pmc.b;
    public final t68 d = new t68();

    public rob(wob wobVar, is4 is4Var) {
        is4 is4Var2;
        this.a = wobVar;
        if (is4Var != null) {
            hs4 a = is4Var.a();
            a.s = um7.n("application/x-media3-cues");
            a.k = is4Var.t;
            a.T = wobVar.p();
            is4Var2 = new is4(a);
        } else {
            is4Var2 = null;
        }
        this.b = is4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = pmc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.db4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rob.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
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
        m7f.p(z);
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
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        this.g = eb4Var;
        fcc m0 = eb4Var.m0(0, 3);
        this.f = m0;
        is4 is4Var = this.b;
        if (is4Var != null) {
            m0.g(is4Var);
            eb4Var.C();
            vv5 vv5Var = new vv5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = vv5Var;
            eb4Var.w0(vv5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(qob qobVar) {
        this.f.getClass();
        byte[] bArr = qobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        t68 t68Var = this.d;
        t68Var.L(length2, bArr);
        this.f.e(length, t68Var);
        this.f.a(qobVar.a, 1, length, 0, null);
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
    public final cb4 a() {
        return this;
    }
}
