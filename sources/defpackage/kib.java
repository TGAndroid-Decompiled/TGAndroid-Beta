package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class kib implements p84 {
    public final pib a;
    public final np4 b;
    public final ArrayList c;
    public v5c f;
    public r84 g;
    public or5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = egc.b;
    public final i18 d = new i18();

    public kib(pib pibVar, np4 np4Var) {
        np4 np4Var2;
        this.a = pibVar;
        if (np4Var != null) {
            mp4 a = np4Var.a();
            a.s = oi7.n("application/x-media3-cues");
            a.k = np4Var.t;
            a.T = pibVar.r();
            np4Var2 = new np4(a);
        } else {
            np4Var2 = null;
        }
        this.b = np4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = egc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.q84 r20, defpackage.w11 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kib.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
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
        u0f.p(z);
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
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        this.g = r84Var;
        v5c e0 = r84Var.e0(0, 3);
        this.f = e0;
        np4 np4Var = this.b;
        if (np4Var != null) {
            e0.g(np4Var);
            r84Var.C();
            or5 or5Var = new or5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = or5Var;
            r84Var.m0(or5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(jib jibVar) {
        this.f.getClass();
        byte[] bArr = jibVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        i18 i18Var = this.d;
        i18Var.L(length2, bArr);
        this.f.e(length, i18Var);
        this.f.a(jibVar.a, 1, length, 0, null);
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
    public final p84 a() {
        return this;
    }
}
