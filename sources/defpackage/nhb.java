package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class nhb implements h94 {
    public final shb a;
    public final np4 b;
    public final ArrayList c;
    public y4c f;
    public j94 g;
    public gr5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ifc.b;
    public final n08 d = new n08();

    public nhb(shb shbVar, np4 np4Var) {
        np4 np4Var2;
        this.a = shbVar;
        if (np4Var != null) {
            mp4 a = np4Var.a();
            a.s = hi7.n("application/x-media3-cues");
            a.k = np4Var.t;
            a.T = shbVar.V();
            np4Var2 = new np4(a);
        } else {
            np4Var2 = null;
        }
        this.b = np4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ifc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.i94 r20, defpackage.v21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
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
        kze.p(z);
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        this.g = j94Var;
        y4c e0 = j94Var.e0(0, 3);
        this.f = e0;
        np4 np4Var = this.b;
        if (np4Var != null) {
            e0.g(np4Var);
            j94Var.B();
            gr5 gr5Var = new gr5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = gr5Var;
            j94Var.m0(gr5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(mhb mhbVar) {
        this.f.getClass();
        byte[] bArr = mhbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        n08 n08Var = this.d;
        n08Var.L(length2, bArr);
        this.f.e(length, n08Var);
        this.f.a(mhbVar.a, 1, length, 0, null);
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
    public final h94 a() {
        return this;
    }
}
