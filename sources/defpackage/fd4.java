package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class fd4 extends ed4 {
    public final bb7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public fd4(bb7 bb7Var, int i, pl2 pl2Var, mz mzVar, LogSessionId logSessionId, int i2) {
        super(2, pl2Var, mzVar);
        this.Z = bb7Var;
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
        zf3 zf3Var = this.P;
        if (zf3Var.g(false)) {
            bufferInfo = zf3Var.a;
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
    public final void M(defpackage.ix4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.M(ix4):void");
    }

    @Override
    public final void N(bf3 bf3Var) {
        long j = this.L;
        cba cbaVar = this.r;
        cbaVar.getClass();
        boolean z = true;
        z = ((cbaVar.a() & 1) == 0 || j == -9223372036854775807L || bf3Var.e - this.w < j) ? false : false;
        long j2 = bf3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final ix4 P(ix4 ix4Var) {
        if (this.a0 == 3 && tq2.h(ix4Var.L)) {
            hx4 a = ix4Var.a();
            a.K = tq2.h;
            return new ix4(a);
        }
        return ix4Var;
    }

    @Override
    public final ix4 Q(ix4 ix4Var) {
        tq2 tq2Var = ix4Var.L;
        if (tq2Var == null || !tq2Var.f()) {
            tq2Var = tq2.h;
        }
        if (this.a0 == 1 && tq2.h(tq2Var)) {
            tq2Var = tq2.h;
        }
        hx4 a = ix4Var.a();
        a.K = tq2Var;
        return new ix4(a);
    }

    @Override
    public final boolean T(bf3 bf3Var) {
        if (!bf3Var.isEndOfStream()) {
            bf3Var.c.getClass();
            if (this.P == null) {
                bf3Var.e -= this.N;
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
    public final void O(ix4 ix4Var) {
    }
}
