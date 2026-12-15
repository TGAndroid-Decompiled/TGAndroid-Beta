package defpackage;

import java.nio.ByteBuffer;
public final class qb1 extends ei0 {
    public final nc3 K;
    public final t68 L;
    public n94 M;
    public long N;

    public qb1() {
        super(6);
        this.K = new nc3(1, 0);
        this.L = new t68();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            nc3 nc3Var = this.K;
            nc3Var.clear();
            rq4 rq4Var = this.c;
            rq4Var.h();
            if (A(rq4Var, nc3Var, 0) == -4 && !nc3Var.isEndOfStream()) {
                long j3 = nc3Var.e;
                this.N = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.M != null && !z) {
                    nc3Var.e();
                    ByteBuffer byteBuffer = nc3Var.c;
                    String str = pmc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        t68 t68Var = this.L;
                        t68Var.L(limit, array);
                        t68Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(t68Var.o());
                        }
                        fArr = fArr2;
                    }
                    if (fArr != null) {
                        this.M.a();
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (n94) obj;
        }
    }

    @Override
    public final void q() {
        n94 n94Var = this.M;
        if (n94Var != null) {
            n94Var.c();
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        n94 n94Var = this.M;
        if (n94Var != null) {
            n94Var.c();
        }
    }
}
