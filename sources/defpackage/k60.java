package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class k60 extends x9a {
    public final xf3 e;
    public final d50 f;
    public final ze3 g;
    public final ze3 h;
    public final v20 i;
    public final x20 j;
    public final gx4 k;
    public boolean l;
    public long m;
    public ze3 n;

    public k60(gx4 gx4Var, gx4 gx4Var2, mmc mmcVar, o14 o14Var, x06 x06Var, twf twfVar, dp2 dp2Var, nx7 nx7Var, pq2 pq2Var, LogSessionId logSessionId) {
        super(gx4Var, nx7Var);
        x20 x20Var;
        boolean z;
        boolean z2;
        s6b s6bVar = new s6b(false);
        ?? q06Var = new q06(4);
        q06Var.d(x06Var);
        q06Var.c(s6bVar);
        v20 v20Var = new v20(twfVar, q06Var.g());
        this.i = v20Var;
        this.k = gx4Var2;
        x20 c = v20Var.c(o14Var, gx4Var2);
        c50 c50Var = v20Var.c;
        d50 d50Var = c50Var.d;
        boolean equals = d50Var.equals(d50.e);
        int i = d50Var.a;
        tjf.q(!equals);
        fx4 fx4Var = new fx4();
        mmc mmcVar2 = mmcVar;
        String str = mmcVar2.b;
        if (str == null) {
            str = gx4Var.t;
            str.getClass();
        }
        fx4Var.s = lt7.n(str);
        fx4Var.O = i;
        fx4Var.M = d50Var.b;
        fx4Var.P = d50Var.c;
        gx4 gx4Var3 = new gx4(fx4Var);
        fx4 a = gx4Var3.a();
        a.s = lt7.n(x9a.i(gx4Var3, ((o16) nx7Var.b.a).a(1)));
        xf3 a2 = dp2Var.a(new gx4(a), logSessionId);
        gx4 gx4Var4 = a2.c;
        this.e = a2;
        try {
            int i2 = new d50(xf3.a(a2.d.getInputFormat(), a2.g, gx4Var4.m)).a;
            if (i2 != i) {
                v20Var.d();
                if (i2 != -1 && i2 <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                tjf.f(z2);
                s6bVar.c = i2;
                x20Var = v20Var.c(o14Var, gx4Var2);
                d50Var = c50Var.d;
            } else {
                x20Var = c;
            }
            this.j = x20Var;
            this.f = d50Var;
            this.g = new ze3(0, 0);
            this.h = new ze3(0, 0);
            if (!Objects.equals(gx4Var3.t, gx4Var4.t)) {
                js a3 = mmcVar2.a();
                String n = lt7.n(gx4Var4.t);
                if (n != null && !lt7.i(n)) {
                    z = false;
                } else {
                    z = true;
                }
                tjf.h(z, "Not an audio MIME type: %s", n);
                a3.c = n;
                mmcVar2 = a3.e();
            }
            pq2Var.C(mmcVar2);
        } catch (RuntimeException e) {
            b2e.c("DefaultCodec", "MediaCodec error", e);
            throw a2.b(e);
        }
    }

    @Override
    public final qh5 j(o14 o14Var, gx4 gx4Var, int i) {
        if (!this.l) {
            this.l = true;
            tjf.q(gx4Var.equals(this.k));
            return this.j;
        }
        return this.i.c(o14Var, gx4Var);
    }

    @Override
    public final ze3 k() {
        xf3 xf3Var = this.e;
        ByteBuffer d = xf3Var.d();
        ze3 ze3Var = this.h;
        ze3Var.c = d;
        MediaCodec.BufferInfo bufferInfo = null;
        if (d == null) {
            return null;
        }
        if (xf3Var.g(false)) {
            bufferInfo = xf3Var.a;
        }
        bufferInfo.getClass();
        ze3Var.e = bufferInfo.presentationTimeUs;
        ze3Var.setFlags(1);
        return ze3Var;
    }

    @Override
    public final gx4 l() {
        xf3 xf3Var = this.e;
        xf3Var.g(false);
        return xf3Var.j;
    }

    @Override
    public final boolean m() {
        return this.e.e();
    }

    @Override
    public final boolean n() {
        boolean z;
        ze3 ze3Var = this.n;
        ze3 ze3Var2 = this.g;
        xf3 xf3Var = this.e;
        if (ze3Var == null && !xf3Var.f(ze3Var2)) {
            return false;
        }
        if (this.i.b()) {
            if (this.n != null) {
                q();
            }
            pe3.c();
            if (this.n == null) {
                ByteBuffer byteBuffer = ze3Var2.c;
                byteBuffer.getClass();
                if (byteBuffer.position() == 0) {
                    z = true;
                    tjf.q(z);
                    long j = this.m;
                    d50 d50Var = this.f;
                    ze3Var2.e = ((j / d50Var.d) * 1000000) / d50Var.a;
                    ze3Var2.addFlag(4);
                    ze3Var2.c();
                    xf3Var.h(ze3Var2);
                    return false;
                }
            }
            z = false;
            tjf.q(z);
            long j2 = this.m;
            d50 d50Var2 = this.f;
            ze3Var2.e = ((j2 / d50Var2.d) * 1000000) / d50Var2.a;
            ze3Var2.addFlag(4);
            ze3Var2.c();
            xf3Var.h(ze3Var2);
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
        ze3 ze3Var = this.n;
        if (ze3Var == null) {
            ze3Var = this.g;
        }
        ByteBuffer byteBuffer = ze3Var.c;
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
            this.n = ze3Var;
            return false;
        }
        long j = this.m;
        d50 d50Var = this.f;
        ze3Var.e = ((j / d50Var.d) * 1000000) / d50Var.a;
        this.m = j + byteBuffer.position();
        ze3Var.setFlags(0);
        ze3Var.c();
        this.e.h(ze3Var);
        this.n = null;
        return true;
    }
}
