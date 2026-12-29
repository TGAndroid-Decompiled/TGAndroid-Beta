package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class k94 extends j94 {
    public final d57 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public k94(d57 d57Var, int i, ui2 ui2Var, vy vyVar, LogSessionId logSessionId, int i2) {
        super(2, ui2Var, vyVar);
        this.Z = d57Var;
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
        vc3 vc3Var = this.P;
        if (vc3Var.g(false)) {
            bufferInfo = vc3Var.a;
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
    public final void M(defpackage.et4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.M(et4):void");
    }

    @Override
    public final void N(xb3 xb3Var) {
        long j = this.L;
        y2a y2aVar = this.r;
        y2aVar.getClass();
        boolean z = true;
        z = ((y2aVar.a() & 1) == 0 || j == -9223372036854775807L || xb3Var.e - this.w < j) ? false : false;
        long j2 = xb3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final et4 P(et4 et4Var) {
        if (this.a0 == 3 && xn2.h(et4Var.L)) {
            dt4 a = et4Var.a();
            a.K = xn2.h;
            return new et4(a);
        }
        return et4Var;
    }

    @Override
    public final et4 Q(et4 et4Var) {
        xn2 xn2Var = et4Var.L;
        if (xn2Var == null || !xn2Var.f()) {
            xn2Var = xn2.h;
        }
        if (this.a0 == 1 && xn2.h(xn2Var)) {
            xn2Var = xn2.h;
        }
        dt4 a = et4Var.a();
        a.K = xn2Var;
        return new et4(a);
    }

    @Override
    public final boolean T(xb3 xb3Var) {
        if (!xb3Var.isEndOfStream()) {
            xb3Var.c.getClass();
            if (this.P == null) {
                xb3Var.e -= this.N;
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
    public final void O(et4 et4Var) {
    }
}
