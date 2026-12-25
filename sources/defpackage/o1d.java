package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
public final class o1d extends x9a {
    public final n1d e;
    public final ezc f;
    public final ze3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public o1d(Context context, gx4 gx4Var, mmc mmcVar, ntf ntfVar, List list, final wj3 wj3Var, dp2 dp2Var, nx7 nx7Var, p0c p0cVar, pq2 pq2Var, long j, boolean z, zp9 zp9Var, LogSessionId logSessionId) {
        super(gx4Var, nx7Var);
        rq2 rq2Var;
        a0d a0dVar;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        rq2 rq2Var2 = gx4Var.L;
        rq2Var2.getClass();
        if (Objects.equals(gx4Var.t, "image/jpeg_r") && rq2Var2.c == 2) {
            rq2Var = new rq2(6, 1, 7, null, -1, -1);
        } else {
            int i = rq2Var2.c;
            if (i != 2 && i != 10) {
                rq2Var = rq2Var2;
            } else {
                rq2Var = rq2.h;
            }
        }
        fx4 a = gx4Var.a();
        a.K = rq2Var;
        ezc ezcVar = new ezc(dp2Var, new gx4(a), zp9Var, ((o16) nx7Var.b.a).a(2), mmcVar, pq2Var, logSessionId);
        this.f = ezcVar;
        this.g = new ze3(0, 0);
        if (ezcVar.h == 2 && rq2.h(rq2Var2)) {
            rq2Var = rq2.h;
        }
        rq2 rq2Var3 = rq2Var;
        try {
            if (z) {
                a0dVar = new qw7(wj3Var);
            } else {
                a0dVar = new a0d(wj3Var) {
                    public final qzc a;

                    {
                        this.a = wj3Var;
                    }

                    @Override
                    public final c0d a(Context context2, rq2 rq2Var4, b0d b0dVar, Executor executor, long j2, boolean z2) {
                        return new s4b(context2, this.a, rq2Var4, b0dVar, executor, z2);
                    }
                };
            }
            n1d n1dVar = new n1d(this, context, a0dVar, rq2Var3, ntfVar, list, p0cVar, j, true);
            this.e = n1dVar;
            n1dVar.a.e();
        } catch (jzc e) {
            throw ve4.e(e);
        }
    }

    @Override
    public final qh5 j(o14 o14Var, gx4 gx4Var, int i) {
        try {
            n1d n1dVar = this.e;
            c0d c0dVar = n1dVar.a;
            c0dVar.i(i);
            return new czc(c0dVar, i, n1dVar.e);
        } catch (jzc e) {
            throw ve4.e(e);
        }
    }

    @Override
    public final ze3 k() {
        ByteBuffer byteBuffer;
        ze3 ze3Var = this.g;
        ezc ezcVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        if (ezcVar.k != null) {
            byteBuffer = ezcVar.k.d();
        } else {
            byteBuffer = null;
        }
        ze3Var.c = byteBuffer;
        if (this.g.c == null) {
            return null;
        }
        ezc ezcVar2 = this.f;
        if (ezcVar2.k != null) {
            xf3 xf3Var = ezcVar2.k;
            if (xf3Var.g(false)) {
                bufferInfo = xf3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        ze3 ze3Var2 = this.g;
        ze3Var2.e = bufferInfo.presentationTimeUs;
        ze3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override
    public final gx4 l() {
        ezc ezcVar = this.f;
        if (ezcVar.k == null) {
            return null;
        }
        xf3 xf3Var = ezcVar.k;
        xf3Var.g(false);
        gx4 gx4Var = xf3Var.j;
        if (gx4Var != null && ezcVar.l != 0) {
            fx4 a = gx4Var.a();
            a.F = ezcVar.l;
            return new gx4(a);
        }
        return gx4Var;
    }

    @Override
    public final boolean m() {
        boolean z;
        boolean z2;
        ezc ezcVar = this.f;
        if (ezcVar.k == null || !ezcVar.k.e()) {
            n1d n1dVar = this.e;
            if (n1dVar.d) {
                z2 = false;
            } else {
                if (n1dVar.h.h != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                synchronized (n1dVar.b) {
                    if (n1dVar.f == 0 && z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void o() {
        this.e.a.release();
        ezc ezcVar = this.f;
        if (ezcVar.k != null) {
            ezcVar.k.i();
        }
        ezcVar.m = true;
    }

    @Override
    public final void p() {
        boolean z;
        if (this.i == 0) {
            this.j = true;
        }
        ezc ezcVar = this.f;
        if (ezcVar.k != null) {
            ezcVar.k.j();
        }
        n1d n1dVar = this.e;
        if (!n1dVar.d) {
            synchronized (n1dVar.b) {
                if (n1dVar.f > 0) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
                n1dVar.f--;
            }
            n1dVar.b();
        }
    }
}
