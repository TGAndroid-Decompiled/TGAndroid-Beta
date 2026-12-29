package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class t50 extends t2a {
    public final vc3 e;
    public final m40 f;
    public final xb3 g;
    public final xb3 h;
    public final e20 i;
    public final g20 j;
    public final et4 k;
    public boolean l;
    public long m;
    public xb3 n;

    public t50(et4 et4Var, et4 et4Var2, d1f d1fVar, ky3 ky3Var, fv5 fv5Var, wki wkiVar, jm2 jm2Var, yr7 yr7Var, vn2 vn2Var, LogSessionId logSessionId) {
        super(et4Var, yr7Var);
        g20 g20Var;
        boolean z;
        boolean z2;
        dya dyaVar = new dya(false);
        ?? yu5Var = new yu5(4);
        yu5Var.d(fv5Var);
        yu5Var.c(dyaVar);
        e20 e20Var = new e20(wkiVar, yu5Var.g());
        this.i = e20Var;
        this.k = et4Var2;
        g20 c = e20Var.c(ky3Var, et4Var2);
        l40 l40Var = e20Var.c;
        m40 m40Var = l40Var.d;
        boolean equals = m40Var.equals(m40.e);
        int i = m40Var.a;
        wyh.q(!equals);
        dt4 dt4Var = new dt4();
        d1f d1fVar2 = d1fVar;
        String str = d1fVar2.b;
        if (str == null) {
            str = et4Var.t;
            str.getClass();
        }
        dt4Var.s = xn7.n(str);
        dt4Var.O = i;
        dt4Var.M = m40Var.b;
        dt4Var.P = m40Var.c;
        et4 et4Var3 = new et4(dt4Var);
        dt4 a = et4Var3.a();
        a.s = xn7.n(t2a.i(et4Var3, ((wv5) yr7Var.b.b).a(1)));
        vc3 b = jm2Var.b(new et4(a), logSessionId);
        et4 et4Var4 = b.c;
        this.e = b;
        try {
            int i2 = new m40(vc3.a(b.d.getInputFormat(), b.g, et4Var4.m)).a;
            if (i2 != i) {
                e20Var.d();
                if (i2 != -1 && i2 <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                wyh.f(z2);
                dyaVar.c = i2;
                g20Var = e20Var.c(ky3Var, et4Var2);
                m40Var = l40Var.d;
            } else {
                g20Var = c;
            }
            this.j = g20Var;
            this.f = m40Var;
            this.g = new xb3(0, 0);
            this.h = new xb3(0, 0);
            if (!Objects.equals(et4Var3.t, et4Var4.t)) {
                ur a2 = d1fVar2.a();
                String n = xn7.n(et4Var4.t);
                if (n != null && !xn7.i(n)) {
                    z = false;
                } else {
                    z = true;
                }
                wyh.h(z, "Not an audio MIME type: %s", n);
                a2.c = n;
                d1fVar2 = a2.e();
            }
            vn2Var.E(d1fVar2);
        } catch (RuntimeException e) {
            tgg.c("DefaultCodec", "MediaCodec error", e);
            throw b.b(e);
        }
    }

    @Override
    public final jd5 j(ky3 ky3Var, et4 et4Var, int i) {
        if (!this.l) {
            this.l = true;
            wyh.q(et4Var.equals(this.k));
            return this.j;
        }
        return this.i.c(ky3Var, et4Var);
    }

    @Override
    public final xb3 k() {
        vc3 vc3Var = this.e;
        ByteBuffer d = vc3Var.d();
        xb3 xb3Var = this.h;
        xb3Var.c = d;
        MediaCodec.BufferInfo bufferInfo = null;
        if (d == null) {
            return null;
        }
        if (vc3Var.g(false)) {
            bufferInfo = vc3Var.a;
        }
        bufferInfo.getClass();
        xb3Var.e = bufferInfo.presentationTimeUs;
        xb3Var.setFlags(1);
        return xb3Var;
    }

    @Override
    public final et4 l() {
        vc3 vc3Var = this.e;
        vc3Var.g(false);
        return vc3Var.j;
    }

    @Override
    public final boolean m() {
        return this.e.e();
    }

    @Override
    public final boolean n() {
        boolean z;
        xb3 xb3Var = this.n;
        xb3 xb3Var2 = this.g;
        vc3 vc3Var = this.e;
        if (xb3Var == null && !vc3Var.f(xb3Var2)) {
            return false;
        }
        if (this.i.b()) {
            if (this.n != null) {
                q();
            }
            nb3.c();
            if (this.n == null) {
                ByteBuffer byteBuffer = xb3Var2.c;
                byteBuffer.getClass();
                if (byteBuffer.position() == 0) {
                    z = true;
                    wyh.q(z);
                    long j = this.m;
                    m40 m40Var = this.f;
                    xb3Var2.e = ((j / m40Var.d) * 1000000) / m40Var.a;
                    xb3Var2.addFlag(4);
                    xb3Var2.c();
                    vc3Var.h(xb3Var2);
                    return false;
                }
            }
            z = false;
            wyh.q(z);
            long j2 = this.m;
            m40 m40Var2 = this.f;
            xb3Var2.e = ((j2 / m40Var2.d) * 1000000) / m40Var2.a;
            xb3Var2.addFlag(4);
            xb3Var2.c();
            vc3Var.h(xb3Var2);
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
        e20 e20Var;
        xb3 xb3Var = this.n;
        if (xb3Var == null) {
            xb3Var = this.g;
        }
        ByteBuffer byteBuffer = xb3Var.c;
        byteBuffer.getClass();
        while (true) {
            e20Var = this.i;
            if (e20Var.b() || !e20Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = e20Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !e20Var.b()) {
            this.n = xb3Var;
            return false;
        }
        long j = this.m;
        m40 m40Var = this.f;
        xb3Var.e = ((j / m40Var.d) * 1000000) / m40Var.a;
        this.m = j + byteBuffer.position();
        xb3Var.setFlags(0);
        xb3Var.c();
        this.e.h(xb3Var);
        this.n = null;
        return true;
    }
}
