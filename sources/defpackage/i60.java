package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class i60 extends paa {
    public final rf3 e;
    public final b50 f;
    public final te3 g;
    public final te3 h;
    public final t20 i;
    public final v20 j;
    public final cx4 k;
    public boolean l;
    public long m;
    public te3 n;

    public i60(cx4 cx4Var, cx4 cx4Var2, y6e y6eVar, l14 l14Var, t06 t06Var, ihh ihhVar, xo2 xo2Var, xx7 xx7Var, jq2 jq2Var, LogSessionId logSessionId) {
        super(cx4Var, xx7Var);
        v20 v20Var;
        boolean z;
        boolean z2;
        k7b k7bVar = new k7b(false);
        ?? m06Var = new m06(4);
        m06Var.d(t06Var);
        m06Var.c(k7bVar);
        t20 t20Var = new t20(ihhVar, m06Var.g());
        this.i = t20Var;
        this.k = cx4Var2;
        v20 c = t20Var.c(l14Var, cx4Var2);
        a50 a50Var = t20Var.c;
        b50 b50Var = a50Var.d;
        boolean equals = b50Var.equals(b50.e);
        int i = b50Var.a;
        i4h.q(!equals);
        bx4 bx4Var = new bx4();
        y6e y6eVar2 = y6eVar;
        String str = y6eVar2.b;
        if (str == null) {
            str = cx4Var.t;
            str.getClass();
        }
        bx4Var.s = vt7.n(str);
        bx4Var.O = i;
        bx4Var.M = b50Var.b;
        bx4Var.P = b50Var.c;
        cx4 cx4Var3 = new cx4(bx4Var);
        bx4 a = cx4Var3.a();
        a.s = vt7.n(paa.i(cx4Var3, ((k16) xx7Var.b.a).a(1)));
        rf3 a2 = xo2Var.a(new cx4(a), logSessionId);
        cx4 cx4Var4 = a2.c;
        this.e = a2;
        try {
            int i2 = new b50(rf3.a(a2.d.getInputFormat(), a2.g, cx4Var4.m)).a;
            if (i2 != i) {
                t20Var.d();
                if (i2 != -1 && i2 <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                i4h.f(z2);
                k7bVar.c = i2;
                v20Var = t20Var.c(l14Var, cx4Var2);
                b50Var = a50Var.d;
            } else {
                v20Var = c;
            }
            this.j = v20Var;
            this.f = b50Var;
            this.g = new te3(0, 0);
            this.h = new te3(0, 0);
            if (!Objects.equals(cx4Var3.t, cx4Var4.t)) {
                hs a3 = y6eVar2.a();
                String n = vt7.n(cx4Var4.t);
                if (n != null && !vt7.i(n)) {
                    z = false;
                } else {
                    z = true;
                }
                i4h.h(z, "Not an audio MIME type: %s", n);
                a3.c = n;
                y6eVar2 = a3.e();
            }
            jq2Var.A(y6eVar2);
        } catch (RuntimeException e) {
            rmf.c("DefaultCodec", "MediaCodec error", e);
            throw a2.b(e);
        }
    }

    @Override
    public final lh5 j(l14 l14Var, cx4 cx4Var, int i) {
        if (!this.l) {
            this.l = true;
            i4h.q(cx4Var.equals(this.k));
            return this.j;
        }
        return this.i.c(l14Var, cx4Var);
    }

    @Override
    public final te3 k() {
        rf3 rf3Var = this.e;
        ByteBuffer d = rf3Var.d();
        te3 te3Var = this.h;
        te3Var.c = d;
        MediaCodec.BufferInfo bufferInfo = null;
        if (d == null) {
            return null;
        }
        if (rf3Var.g(false)) {
            bufferInfo = rf3Var.a;
        }
        bufferInfo.getClass();
        te3Var.e = bufferInfo.presentationTimeUs;
        te3Var.setFlags(1);
        return te3Var;
    }

    @Override
    public final cx4 l() {
        rf3 rf3Var = this.e;
        rf3Var.g(false);
        return rf3Var.j;
    }

    @Override
    public final boolean m() {
        return this.e.e();
    }

    @Override
    public final boolean n() {
        boolean z;
        te3 te3Var = this.n;
        te3 te3Var2 = this.g;
        rf3 rf3Var = this.e;
        if (te3Var == null && !rf3Var.f(te3Var2)) {
            return false;
        }
        if (this.i.b()) {
            if (this.n != null) {
                q();
            }
            je3.c();
            if (this.n == null) {
                ByteBuffer byteBuffer = te3Var2.c;
                byteBuffer.getClass();
                if (byteBuffer.position() == 0) {
                    z = true;
                    i4h.q(z);
                    long j = this.m;
                    b50 b50Var = this.f;
                    te3Var2.e = ((j / b50Var.d) * 1000000) / b50Var.a;
                    te3Var2.addFlag(4);
                    te3Var2.c();
                    rf3Var.h(te3Var2);
                    return false;
                }
            }
            z = false;
            i4h.q(z);
            long j2 = this.m;
            b50 b50Var2 = this.f;
            te3Var2.e = ((j2 / b50Var2.d) * 1000000) / b50Var2.a;
            te3Var2.addFlag(4);
            te3Var2.c();
            rf3Var.h(te3Var2);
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
        t20 t20Var;
        te3 te3Var = this.n;
        if (te3Var == null) {
            te3Var = this.g;
        }
        ByteBuffer byteBuffer = te3Var.c;
        byteBuffer.getClass();
        while (true) {
            t20Var = this.i;
            if (t20Var.b() || !t20Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = t20Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !t20Var.b()) {
            this.n = te3Var;
            return false;
        }
        long j = this.m;
        b50 b50Var = this.f;
        te3Var.e = ((j / b50Var.d) * 1000000) / b50Var.a;
        this.m = j + byteBuffer.position();
        te3Var.setFlags(0);
        te3Var.c();
        this.e.h(te3Var);
        this.n = null;
        return true;
    }
}
