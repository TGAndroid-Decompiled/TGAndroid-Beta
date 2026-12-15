package defpackage;

import java.nio.ByteBuffer;
public final class qb1 extends ei0 {
    public final nc3 K;
    public final s68 L;
    public m94 M;
    public long N;

    public qb1() {
        super(6);
        this.K = new nc3(1, 0);
        this.L = new s68();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            nc3 nc3Var = this.K;
            nc3Var.clear();
            qq4 qq4Var = this.c;
            qq4Var.h();
            if (A(qq4Var, nc3Var, 0) == -4 && !nc3Var.isEndOfStream()) {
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
                    String str = nmc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        s68 s68Var = this.L;
                        s68Var.L(limit, array);
                        s68Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(s68Var.o());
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
            this.M = (m94) obj;
        }
    }

    @Override
    public final void q() {
        m94 m94Var = this.M;
        if (m94Var != null) {
            m94Var.c();
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        m94 m94Var = this.M;
        if (m94Var != null) {
            m94Var.c();
        }
    }
}
