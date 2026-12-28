package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class j94 extends i94 {
    public final w37 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public j94(w37 w37Var, int i, ti2 ti2Var, vy vyVar, LogSessionId logSessionId, int i2) {
        super(2, ti2Var, vyVar);
        this.Z = w37Var;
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
        uc3 uc3Var = this.P;
        if (uc3Var.g(false)) {
            bufferInfo = uc3Var.a;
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
    public final void M(defpackage.dt4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j94.M(dt4):void");
    }

    @Override
    public final void N(wb3 wb3Var) {
        long j = this.L;
        f1a f1aVar = this.r;
        f1aVar.getClass();
        boolean z = true;
        z = ((f1aVar.a() & 1) == 0 || j == -9223372036854775807L || wb3Var.e - this.w < j) ? false : false;
        long j2 = wb3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final dt4 P(dt4 dt4Var) {
        if (this.a0 == 3 && wn2.h(dt4Var.L)) {
            ct4 a = dt4Var.a();
            a.K = wn2.h;
            return new dt4(a);
        }
        return dt4Var;
    }

    @Override
    public final dt4 Q(dt4 dt4Var) {
        wn2 wn2Var = dt4Var.L;
        if (wn2Var == null || !wn2Var.f()) {
            wn2Var = wn2.h;
        }
        if (this.a0 == 1 && wn2.h(wn2Var)) {
            wn2Var = wn2.h;
        }
        ct4 a = dt4Var.a();
        a.K = wn2Var;
        return new dt4(a);
    }

    @Override
    public final boolean T(wb3 wb3Var) {
        if (!wb3Var.isEndOfStream()) {
            wb3Var.c.getClass();
            if (this.P == null) {
                wb3Var.e -= this.N;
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
    public final void O(dt4 dt4Var) {
    }
}
