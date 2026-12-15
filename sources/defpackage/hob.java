package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class hob implements za4 {
    public final mob a;
    public final fs4 b;
    public final ArrayList c;
    public wbc f;
    public bb4 g;
    public sv5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = gmc.b;
    public final p68 d = new p68();

    public hob(mob mobVar, fs4 fs4Var) {
        fs4 fs4Var2;
        this.a = mobVar;
        if (fs4Var != null) {
            es4 a = fs4Var.a();
            a.s = qm7.n("application/x-media3-cues");
            a.k = fs4Var.t;
            a.T = mobVar.p();
            fs4Var2 = new fs4(a);
        } else {
            fs4Var2 = null;
        }
        this.b = fs4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = gmc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ab4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hob.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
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
        a7f.p(z);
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
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        this.g = bb4Var;
        wbc m0 = bb4Var.m0(0, 3);
        this.f = m0;
        fs4 fs4Var = this.b;
        if (fs4Var != null) {
            m0.g(fs4Var);
            bb4Var.C();
            sv5 sv5Var = new sv5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = sv5Var;
            bb4Var.w0(sv5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(gob gobVar) {
        this.f.getClass();
        byte[] bArr = gobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        p68 p68Var = this.d;
        p68Var.L(length2, bArr);
        this.f.e(length, p68Var);
        this.f.a(gobVar.a, 1, length, 0, null);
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
    public final za4 a() {
        return this;
    }
}
