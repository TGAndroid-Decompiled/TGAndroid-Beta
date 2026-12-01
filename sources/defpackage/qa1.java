package defpackage;

import java.nio.ByteBuffer;
public final class qa1 extends fh0 {
    public final ya3 K;
    public final m28 L;
    public v74 M;
    public long N;

    public qa1() {
        super(6);
        this.K = new ya3(1, 0);
        this.L = new m28();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ya3 ya3Var = this.K;
            ya3Var.clear();
            jl4 jl4Var = this.c;
            jl4Var.g();
            if (A(jl4Var, ya3Var, 0) == -4 && !ya3Var.isEndOfStream()) {
                long j3 = ya3Var.e;
                this.N = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.M != null && !z) {
                    ya3Var.c();
                    ByteBuffer byteBuffer = ya3Var.c;
                    String str = jhc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        m28 m28Var = this.L;
                        m28Var.L(limit, array);
                        m28Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(m28Var.o());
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
            this.M = (v74) obj;
        }
    }

    @Override
    public final void q() {
        v74 v74Var = this.M;
        if (v74Var != null) {
            v74Var.c();
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        v74 v74Var = this.M;
        if (v74Var != null) {
            v74Var.c();
        }
    }
}
