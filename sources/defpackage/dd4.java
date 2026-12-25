package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class dd4 extends cd4 {
    public final ma7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public dd4(ma7 ma7Var, int i, nl2 nl2Var, mz mzVar, LogSessionId logSessionId, int i2) {
        super(2, nl2Var, mzVar);
        this.Z = ma7Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        long j;
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        xf3 xf3Var = this.P;
        if (xf3Var.g(false)) {
            bufferInfo = xf3Var.a;
        } else {
            bufferInfo = null;
        }
        if (bufferInfo != null) {
            long j2 = bufferInfo.presentationTimeUs;
            long j3 = j2 - this.N;
            if (j3 >= 0) {
                ArrayList arrayList = this.b0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (((Long) arrayList.get(i)).longValue() == j2) {
                        arrayList.remove(i);
                    }
                }
                long j4 = this.f0;
                long j5 = this.c0;
                if (j5 != -9223372036854775807L && j4 != -9223372036854775807L && j3 < j4) {
                    this.P.j();
                    return true;
                } else if (this.O.d() != this.e0 && this.O.h(j3)) {
                    this.P.k(j3, true);
                    if (j5 != -9223372036854775807L) {
                        long j6 = this.f0;
                        if (j6 == -9223372036854775807L) {
                            j = j3 + j5;
                        } else {
                            j = j6 + j5;
                        }
                        this.f0 = j;
                    }
                    return true;
                }
            }
            this.P.j();
            return true;
        }
        return false;
    }

    @Override
    public final void M(defpackage.gx4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd4.M(gx4):void");
    }

    @Override
    public final void N(ze3 ze3Var) {
        long j = this.L;
        caa caaVar = this.r;
        caaVar.getClass();
        boolean z = true;
        z = ((caaVar.a() & 1) == 0 || j == -9223372036854775807L || ze3Var.e - this.w < j) ? false : false;
        long j2 = ze3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final gx4 P(gx4 gx4Var) {
        if (this.a0 == 3 && rq2.h(gx4Var.L)) {
            fx4 a = gx4Var.a();
            a.K = rq2.h;
            return new gx4(a);
        }
        return gx4Var;
    }

    @Override
    public final gx4 Q(gx4 gx4Var) {
        rq2 rq2Var = gx4Var.L;
        if (rq2Var == null || !rq2Var.f()) {
            rq2Var = rq2.h;
        }
        if (this.a0 == 1 && rq2.h(rq2Var)) {
            rq2Var = rq2.h;
        }
        fx4 a = gx4Var.a();
        a.K = rq2Var;
        return new gx4(a);
    }

    @Override
    public final boolean T(ze3 ze3Var) {
        if (!ze3Var.isEndOfStream()) {
            ze3Var.c.getClass();
            if (this.P == null) {
                ze3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override
    public final long g(long j, long j2) {
        if (this.n == 1) {
            return 1000000L;
        }
        int i = this.e0;
        if (i == -1) {
            return 10000L;
        }
        return i * 2000;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override
    public final void O(gx4 gx4Var) {
    }
}
