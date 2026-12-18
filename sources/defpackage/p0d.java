package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
public final class p0d extends j9a {
    public final o0d e;
    public final eyc f;
    public final xd3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public p0d(Context context, ew4 ew4Var, qlc qlcVar, jsf jsfVar, List list, final ui3 ui3Var, do2 do2Var, qw7 qw7Var, t6c t6cVar, pp2 pp2Var, long j, boolean z, hp9 hp9Var, LogSessionId logSessionId) {
        super(ew4Var, qw7Var);
        rp2 rp2Var;
        bzc bzcVar;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        rp2 rp2Var2 = ew4Var.L;
        rp2Var2.getClass();
        if (Objects.equals(ew4Var.t, "image/jpeg_r") && rp2Var2.c == 2) {
            rp2Var = new rp2(6, 1, 7, null, -1, -1);
        } else {
            int i = rp2Var2.c;
            if (i != 2 && i != 10) {
                rp2Var = rp2Var2;
            } else {
                rp2Var = rp2.h;
            }
        }
        dw4 a = ew4Var.a();
        a.K = rp2Var;
        eyc eycVar = new eyc(do2Var, new ew4(a), hp9Var, ((l06) qw7Var.b.a).a(2), qlcVar, pp2Var, logSessionId);
        this.f = eycVar;
        this.g = new xd3(0, 0);
        if (eycVar.h == 2 && rp2.h(rp2Var2)) {
            rp2Var = rp2.h;
        }
        rp2 rp2Var3 = rp2Var;
        try {
            if (z) {
                bzcVar = new tv7(ui3Var);
            } else {
                bzcVar = new bzc(ui3Var) {
                    public final ryc a;

                    {
                        this.a = ui3Var;
                    }

                    @Override
                    public final dzc a(Context context2, rp2 rp2Var4, czc czcVar, Executor executor, long j2, boolean z2) {
                        return new v3b(context2, this.a, rp2Var4, czcVar, executor, z2);
                    }
                };
            }
            o0d o0dVar = new o0d(this, context, bzcVar, rp2Var3, jsfVar, list, t6cVar, j, true);
            this.e = o0dVar;
            o0dVar.a.e();
        } catch (kyc e) {
            throw td4.e(e);
        }
    }

    @Override
    public final ng5 j(j04 j04Var, ew4 ew4Var, int i) {
        try {
            o0d o0dVar = this.e;
            dzc dzcVar = o0dVar.a;
            dzcVar.i(i);
            return new cyc(dzcVar, i, o0dVar.e);
        } catch (kyc e) {
            throw td4.e(e);
        }
    }

    @Override
    public final xd3 k() {
        ByteBuffer byteBuffer;
        xd3 xd3Var = this.g;
        eyc eycVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        if (eycVar.k != null) {
            byteBuffer = eycVar.k.d();
        } else {
            byteBuffer = null;
        }
        xd3Var.c = byteBuffer;
        if (this.g.c == null) {
            return null;
        }
        eyc eycVar2 = this.f;
        if (eycVar2.k != null) {
            we3 we3Var = eycVar2.k;
            if (we3Var.g(false)) {
                bufferInfo = we3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        xd3 xd3Var2 = this.g;
        xd3Var2.e = bufferInfo.presentationTimeUs;
        xd3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override
    public final ew4 l() {
        eyc eycVar = this.f;
        if (eycVar.k == null) {
            return null;
        }
        we3 we3Var = eycVar.k;
        we3Var.g(false);
        ew4 ew4Var = we3Var.j;
        if (ew4Var != null && eycVar.l != 0) {
            dw4 a = ew4Var.a();
            a.F = eycVar.l;
            return new ew4(a);
        }
        return ew4Var;
    }

    @Override
    public final boolean m() {
        boolean z;
        boolean z2;
        eyc eycVar = this.f;
        if (eycVar.k == null || !eycVar.k.e()) {
            o0d o0dVar = this.e;
            if (o0dVar.d) {
                z2 = false;
            } else {
                if (o0dVar.h.h != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                synchronized (o0dVar.b) {
                    if (o0dVar.f == 0 && z) {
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
        eyc eycVar = this.f;
        if (eycVar.k != null) {
            eycVar.k.i();
        }
        eycVar.m = true;
    }

    @Override
    public final void p() {
        boolean z;
        if (this.i == 0) {
            this.j = true;
        }
        eyc eycVar = this.f;
        if (eycVar.k != null) {
            eycVar.k.j();
        }
        o0d o0dVar = this.e;
        if (!o0dVar.d) {
            synchronized (o0dVar.b) {
                if (o0dVar.f > 0) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
                o0dVar.f--;
            }
            o0dVar.b();
        }
    }
}
