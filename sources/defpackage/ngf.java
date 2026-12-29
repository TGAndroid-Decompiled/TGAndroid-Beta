package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
public final class ngf extends t2a {
    public final mgf e;
    public final bef f;
    public final xb3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public ngf(Context context, et4 et4Var, d1f d1fVar, d8i d8iVar, List list, final vg3 vg3Var, jm2 jm2Var, yr7 yr7Var, tlb tlbVar, vn2 vn2Var, long j, boolean z, gj9 gj9Var, LogSessionId logSessionId) {
        super(et4Var, yr7Var);
        xn2 xn2Var;
        yef yefVar;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        xn2 xn2Var2 = et4Var.L;
        xn2Var2.getClass();
        if (Objects.equals(et4Var.t, "image/jpeg_r") && xn2Var2.c == 2) {
            xn2Var = new xn2(6, 1, 7, null, -1, -1);
        } else {
            int i = xn2Var2.c;
            if (i != 2 && i != 10) {
                xn2Var = xn2Var2;
            } else {
                xn2Var = xn2.h;
            }
        }
        dt4 a = et4Var.a();
        a.K = xn2Var;
        bef befVar = new bef(jm2Var, new et4(a), gj9Var, ((wv5) yr7Var.b.b).a(2), d1fVar, vn2Var, logSessionId);
        this.f = befVar;
        this.g = new xb3(0, 0);
        if (befVar.h == 2 && xn2.h(xn2Var2)) {
            xn2Var = xn2.h;
        }
        xn2 xn2Var3 = xn2Var;
        try {
            if (z) {
                yefVar = new br7(vg3Var);
            } else {
                yefVar = new yef(vg3Var) {
                    public final oef a;

                    {
                        this.a = vg3Var;
                    }

                    @Override
                    public final aff a(Context context2, xn2 xn2Var4, zef zefVar, Executor executor, long j2, boolean z2) {
                        return new dwa(context2, this.a, xn2Var4, zefVar, executor, z2);
                    }
                };
            }
            mgf mgfVar = new mgf(this, context, yefVar, xn2Var3, d8iVar, list, tlbVar, j, true);
            this.e = mgfVar;
            mgfVar.a.e();
        } catch (hef e) {
            throw cb4.e(e);
        }
    }

    @Override
    public final jd5 j(ky3 ky3Var, et4 et4Var, int i) {
        try {
            mgf mgfVar = this.e;
            aff affVar = mgfVar.a;
            affVar.i(i);
            return new zdf(affVar, i, mgfVar.e);
        } catch (hef e) {
            throw cb4.e(e);
        }
    }

    @Override
    public final xb3 k() {
        ByteBuffer byteBuffer;
        xb3 xb3Var = this.g;
        bef befVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        if (befVar.k != null) {
            byteBuffer = befVar.k.d();
        } else {
            byteBuffer = null;
        }
        xb3Var.c = byteBuffer;
        if (this.g.c == null) {
            return null;
        }
        bef befVar2 = this.f;
        if (befVar2.k != null) {
            vc3 vc3Var = befVar2.k;
            if (vc3Var.g(false)) {
                bufferInfo = vc3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        xb3 xb3Var2 = this.g;
        xb3Var2.e = bufferInfo.presentationTimeUs;
        xb3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override
    public final et4 l() {
        bef befVar = this.f;
        if (befVar.k == null) {
            return null;
        }
        vc3 vc3Var = befVar.k;
        vc3Var.g(false);
        et4 et4Var = vc3Var.j;
        if (et4Var != null && befVar.l != 0) {
            dt4 a = et4Var.a();
            a.F = befVar.l;
            return new et4(a);
        }
        return et4Var;
    }

    @Override
    public final boolean m() {
        boolean z;
        boolean z2;
        bef befVar = this.f;
        if (befVar.k == null || !befVar.k.e()) {
            mgf mgfVar = this.e;
            if (mgfVar.d) {
                z2 = false;
            } else {
                if (mgfVar.h.h != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                synchronized (mgfVar.b) {
                    if (mgfVar.f == 0 && z) {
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
        bef befVar = this.f;
        if (befVar.k != null) {
            befVar.k.i();
        }
        befVar.m = true;
    }

    @Override
    public final void p() {
        boolean z;
        if (this.i == 0) {
            this.j = true;
        }
        bef befVar = this.f;
        if (befVar.k != null) {
            befVar.k.j();
        }
        mgf mgfVar = this.e;
        if (!mgfVar.d) {
            synchronized (mgfVar.b) {
                if (mgfVar.f > 0) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.q(z);
                mgfVar.f--;
            }
            mgfVar.b();
        }
    }
}
