package defpackage;

import java.nio.ByteBuffer;
public final class qb1 extends ei0 {
    public final nc3 K;
    public final p68 L;
    public k94 M;
    public long N;

    public qb1() {
        super(6);
        this.K = new nc3(1, 0);
        this.L = new p68();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            nc3 nc3Var = this.K;
            nc3Var.clear();
            oq4 oq4Var = this.c;
            oq4Var.c();
            if (A(oq4Var, nc3Var, 0) == -4 && !nc3Var.isEndOfStream()) {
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
                    String str = gmc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        p68 p68Var = this.L;
                        p68Var.L(limit, array);
                        p68Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(p68Var.o());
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
            this.M = (k94) obj;
        }
    }

    @Override
    public final void q() {
        k94 k94Var = this.M;
        if (k94Var != null) {
            k94Var.c();
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        k94 k94Var = this.M;
        if (k94Var != null) {
            k94Var.c();
        }
    }
}
