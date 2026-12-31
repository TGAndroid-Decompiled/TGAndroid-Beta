package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class j74 extends i74 {
    public final f17 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public j74(f17 f17Var, int i, hh2 hh2Var, ry ryVar, LogSessionId logSessionId, int i2) {
        super(2, hh2Var, ryVar);
        this.Z = f17Var;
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
        gb3 gb3Var = this.P;
        if (gb3Var.g(false)) {
            bufferInfo = gb3Var.a;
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
    public final void M(defpackage.qq4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j74.M(qq4):void");
    }

    @Override
    public final void N(ia3 ia3Var) {
        long j = this.L;
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        boolean z = true;
        z = ((ax9Var.a() & 1) == 0 || j == -9223372036854775807L || ia3Var.e - this.w < j) ? false : false;
        long j2 = ia3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final qq4 P(qq4 qq4Var) {
        if (this.a0 == 3 && jm2.h(qq4Var.L)) {
            pq4 a = qq4Var.a();
            a.K = jm2.h;
            return new qq4(a);
        }
        return qq4Var;
    }

    @Override
    public final qq4 Q(qq4 qq4Var) {
        jm2 jm2Var = qq4Var.L;
        if (jm2Var == null || !jm2Var.f()) {
            jm2Var = jm2.h;
        }
        if (this.a0 == 1 && jm2.h(jm2Var)) {
            jm2Var = jm2.h;
        }
        pq4 a = qq4Var.a();
        a.K = jm2Var;
        return new qq4(a);
    }

    @Override
    public final boolean T(ia3 ia3Var) {
        if (!ia3Var.isEndOfStream()) {
            ia3Var.c.getClass();
            if (this.P == null) {
                ia3Var.e -= this.N;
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
    public final void O(qq4 qq4Var) {
    }
}
