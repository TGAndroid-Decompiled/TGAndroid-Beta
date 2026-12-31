package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class o50 extends vw9 {
    public final gb3 e;
    public final h40 f;
    public final ia3 g;
    public final ia3 h;
    public final z10 i;
    public final b20 j;
    public final qq4 k;
    public boolean l;
    public long m;
    public ia3 n;

    public o50(qq4 qq4Var, qq4 qq4Var2, n9f n9fVar, tw3 tw3Var, vr5 vr5Var, hsi hsiVar, wk2 wk2Var, tn7 tn7Var, hm2 hm2Var, LogSessionId logSessionId) {
        super(qq4Var, tn7Var);
        b20 b20Var;
        boolean z;
        boolean z2;
        lra lraVar = new lra(false);
        ?? pr5Var = new pr5(4);
        pr5Var.d(vr5Var);
        pr5Var.c(lraVar);
        z10 z10Var = new z10(hsiVar, pr5Var.g());
        this.i = z10Var;
        this.k = qq4Var2;
        b20 c = z10Var.c(tw3Var, qq4Var2);
        g40 g40Var = z10Var.c;
        h40 h40Var = g40Var.d;
        boolean equals = h40Var.equals(h40.e);
        int i = h40Var.a;
        a7i.q(!equals);
        pq4 pq4Var = new pq4();
        n9f n9fVar2 = n9fVar;
        String str = n9fVar2.b;
        if (str == null) {
            str = qq4Var.t;
            str.getClass();
        }
        pq4Var.s = rj7.n(str);
        pq4Var.O = i;
        pq4Var.M = h40Var.b;
        pq4Var.P = h40Var.c;
        qq4 qq4Var3 = new qq4(pq4Var);
        pq4 a = qq4Var3.a();
        a.s = rj7.n(vw9.i(qq4Var3, ((ms5) tn7Var.b.a).a(1)));
        gb3 b = wk2Var.b(new qq4(a), logSessionId);
        qq4 qq4Var4 = b.c;
        this.e = b;
        try {
            int i2 = new h40(gb3.a(b.d.getInputFormat(), b.g, qq4Var4.m)).a;
            if (i2 != i) {
                z10Var.d();
                if (i2 != -1 && i2 <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                a7i.f(z2);
                lraVar.c = i2;
                b20Var = z10Var.c(tw3Var, qq4Var2);
                h40Var = g40Var.d;
            } else {
                b20Var = c;
            }
            this.j = b20Var;
            this.f = h40Var;
            this.g = new ia3(0, 0);
            this.h = new ia3(0, 0);
            if (!Objects.equals(qq4Var3.t, qq4Var4.t)) {
                wr a2 = n9fVar2.a();
                String n = rj7.n(qq4Var4.t);
                if (n != null && !rj7.i(n)) {
                    z = false;
                } else {
                    z = true;
                }
                a7i.h(z, "Not an audio MIME type: %s", n);
                a2.c = n;
                n9fVar2 = a2.e();
            }
            hm2Var.H(n9fVar2);
        } catch (RuntimeException e) {
            log.c("DefaultCodec", "MediaCodec error", e);
            throw b.b(e);
        }
    }

    @Override
    public final pa5 j(tw3 tw3Var, qq4 qq4Var, int i) {
        if (!this.l) {
            this.l = true;
            a7i.q(qq4Var.equals(this.k));
            return this.j;
        }
        return this.i.c(tw3Var, qq4Var);
    }

    @Override
    public final ia3 k() {
        gb3 gb3Var = this.e;
        ByteBuffer d = gb3Var.d();
        ia3 ia3Var = this.h;
        ia3Var.c = d;
        MediaCodec.BufferInfo bufferInfo = null;
        if (d == null) {
            return null;
        }
        if (gb3Var.g(false)) {
            bufferInfo = gb3Var.a;
        }
        bufferInfo.getClass();
        ia3Var.e = bufferInfo.presentationTimeUs;
        ia3Var.setFlags(1);
        return ia3Var;
    }

    @Override
    public final qq4 l() {
        gb3 gb3Var = this.e;
        gb3Var.g(false);
        return gb3Var.j;
    }

    @Override
    public final boolean m() {
        return this.e.e();
    }

    @Override
    public final boolean n() {
        boolean z;
        ia3 ia3Var = this.n;
        ia3 ia3Var2 = this.g;
        gb3 gb3Var = this.e;
        if (ia3Var == null && !gb3Var.f(ia3Var2)) {
            return false;
        }
        if (this.i.b()) {
            if (this.n != null) {
                q();
            }
            y93.c();
            if (this.n == null) {
                ByteBuffer byteBuffer = ia3Var2.c;
                byteBuffer.getClass();
                if (byteBuffer.position() == 0) {
                    z = true;
                    a7i.q(z);
                    long j = this.m;
                    h40 h40Var = this.f;
                    ia3Var2.e = ((j / h40Var.d) * 1000000) / h40Var.a;
                    ia3Var2.addFlag(4);
                    ia3Var2.c();
                    gb3Var.h(ia3Var2);
                    return false;
                }
            }
            z = false;
            a7i.q(z);
            long j2 = this.m;
            h40 h40Var2 = this.f;
            ia3Var2.e = ((j2 / h40Var2.d) * 1000000) / h40Var2.a;
            ia3Var2.addFlag(4);
            ia3Var2.c();
            gb3Var.h(ia3Var2);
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
        z10 z10Var;
        ia3 ia3Var = this.n;
        if (ia3Var == null) {
            ia3Var = this.g;
        }
        ByteBuffer byteBuffer = ia3Var.c;
        byteBuffer.getClass();
        while (true) {
            z10Var = this.i;
            if (z10Var.b() || !z10Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = z10Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !z10Var.b()) {
            this.n = ia3Var;
            return false;
        }
        long j = this.m;
        h40 h40Var = this.f;
        ia3Var.e = ((j / h40Var.d) * 1000000) / h40Var.a;
        this.m = j + byteBuffer.position();
        ia3Var.setFlags(0);
        ia3Var.c();
        this.e.h(ia3Var);
        this.n = null;
        return true;
    }
}
