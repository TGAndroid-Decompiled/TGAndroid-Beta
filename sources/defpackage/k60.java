package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class k60 extends xaa {
    public final zf3 e;
    public final d50 f;
    public final bf3 g;
    public final bf3 h;
    public final v20 i;
    public final x20 j;
    public final ix4 k;
    public boolean l;
    public long m;
    public bf3 n;

    public k60(ix4 ix4Var, ix4 ix4Var2, unc uncVar, q14 q14Var, b16 b16Var, cyf cyfVar, fp2 fp2Var, by7 by7Var, rq2 rq2Var, LogSessionId logSessionId) {
        super(ix4Var, by7Var);
        x20 x20Var;
        boolean z;
        boolean z2;
        r7b r7bVar = new r7b(false);
        ?? u06Var = new u06(4);
        u06Var.d(b16Var);
        u06Var.c(r7bVar);
        v20 v20Var = new v20(cyfVar, u06Var.g());
        this.i = v20Var;
        this.k = ix4Var2;
        x20 c = v20Var.c(q14Var, ix4Var2);
        c50 c50Var = v20Var.c;
        d50 d50Var = c50Var.d;
        boolean equals = d50Var.equals(d50.e);
        int i = d50Var.a;
        alf.q(!equals);
        hx4 hx4Var = new hx4();
        unc uncVar2 = uncVar;
        String str = uncVar2.b;
        if (str == null) {
            str = ix4Var.t;
            str.getClass();
        }
        hx4Var.s = zt7.n(str);
        hx4Var.O = i;
        hx4Var.M = d50Var.b;
        hx4Var.P = d50Var.c;
        ix4 ix4Var3 = new ix4(hx4Var);
        hx4 a = ix4Var3.a();
        a.s = zt7.n(xaa.i(ix4Var3, ((s16) by7Var.b.a).a(1)));
        zf3 a2 = fp2Var.a(new ix4(a), logSessionId);
        ix4 ix4Var4 = a2.c;
        this.e = a2;
        try {
            int i2 = new d50(zf3.a(a2.d.getInputFormat(), a2.g, ix4Var4.m)).a;
            if (i2 != i) {
                v20Var.d();
                if (i2 != -1 && i2 <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                alf.f(z2);
                r7bVar.c = i2;
                x20Var = v20Var.c(q14Var, ix4Var2);
                d50Var = c50Var.d;
            } else {
                x20Var = c;
            }
            this.j = x20Var;
            this.f = d50Var;
            this.g = new bf3(0, 0);
            this.h = new bf3(0, 0);
            if (!Objects.equals(ix4Var3.t, ix4Var4.t)) {
                js a3 = uncVar2.a();
                String n = zt7.n(ix4Var4.t);
                if (n != null && !zt7.i(n)) {
                    z = false;
                } else {
                    z = true;
                }
                alf.h(z, "Not an audio MIME type: %s", n);
                a3.c = n;
                uncVar2 = a3.e();
            }
            rq2Var.C(uncVar2);
        } catch (RuntimeException e) {
            j3e.c("DefaultCodec", "MediaCodec error", e);
            throw a2.b(e);
        }
    }

    @Override
    public final uh5 j(q14 q14Var, ix4 ix4Var, int i) {
        if (!this.l) {
            this.l = true;
            alf.q(ix4Var.equals(this.k));
            return this.j;
        }
        return this.i.c(q14Var, ix4Var);
    }

    @Override
    public final bf3 k() {
        zf3 zf3Var = this.e;
        ByteBuffer d = zf3Var.d();
        bf3 bf3Var = this.h;
        bf3Var.c = d;
        MediaCodec.BufferInfo bufferInfo = null;
        if (d == null) {
            return null;
        }
        if (zf3Var.g(false)) {
            bufferInfo = zf3Var.a;
        }
        bufferInfo.getClass();
        bf3Var.e = bufferInfo.presentationTimeUs;
        bf3Var.setFlags(1);
        return bf3Var;
    }

    @Override
    public final ix4 l() {
        zf3 zf3Var = this.e;
        zf3Var.g(false);
        return zf3Var.j;
    }

    @Override
    public final boolean m() {
        return this.e.e();
    }

    @Override
    public final boolean n() {
        boolean z;
        bf3 bf3Var = this.n;
        bf3 bf3Var2 = this.g;
        zf3 zf3Var = this.e;
        if (bf3Var == null && !zf3Var.f(bf3Var2)) {
            return false;
        }
        if (this.i.b()) {
            if (this.n != null) {
                q();
            }
            re3.c();
            if (this.n == null) {
                ByteBuffer byteBuffer = bf3Var2.c;
                byteBuffer.getClass();
                if (byteBuffer.position() == 0) {
                    z = true;
                    alf.q(z);
                    long j = this.m;
                    d50 d50Var = this.f;
                    bf3Var2.e = ((j / d50Var.d) * 1000000) / d50Var.a;
                    bf3Var2.addFlag(4);
                    bf3Var2.c();
                    zf3Var.h(bf3Var2);
                    return false;
                }
            }
            z = false;
            alf.q(z);
            long j2 = this.m;
            d50 d50Var2 = this.f;
            bf3Var2.e = ((j2 / d50Var2.d) * 1000000) / d50Var2.a;
            bf3Var2.addFlag(4);
            bf3Var2.c();
            zf3Var.h(bf3Var2);
            return false;
        }
        return q();
    }

    @Override
    public final void o() {
        this.i.d();
        this.e.i();
    }

    @Override
    public final void p() {
        this.e.j();
    }

    public final boolean q() {
        v20 v20Var;
        bf3 bf3Var = this.n;
        if (bf3Var == null) {
            bf3Var = this.g;
        }
        ByteBuffer byteBuffer = bf3Var.c;
        byteBuffer.getClass();
        while (true) {
            v20Var = this.i;
            if (v20Var.b() || !v20Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = v20Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !v20Var.b()) {
            this.n = bf3Var;
            return false;
        }
        long j = this.m;
        d50 d50Var = this.f;
        bf3Var.e = ((j / d50Var.d) * 1000000) / d50Var.a;
        this.m = j + byteBuffer.position();
        bf3Var.setFlags(0);
        bf3Var.c();
        this.e.h(bf3Var);
        this.n = null;
        return true;
    }
}
