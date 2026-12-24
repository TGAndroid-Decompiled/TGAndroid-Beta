package defpackage;

import java.nio.ByteBuffer;
public final class nb1 extends ei0 {
    public final ic3 K;
    public final m88 L;
    public k94 M;
    public long N;

    public nb1() {
        super(6);
        this.K = new ic3(1, 0);
        this.L = new m88();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ic3 ic3Var = this.K;
            ic3Var.clear();
            fn4 fn4Var = this.c;
            fn4Var.k();
            if (A(fn4Var, ic3Var, 0) == -4 && !ic3Var.isEndOfStream()) {
                long j3 = ic3Var.e;
                this.N = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.M != null && !z) {
                    ic3Var.d();
                    ByteBuffer byteBuffer = ic3Var.c;
                    String str = spc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        m88 m88Var = this.L;
                        m88Var.L(limit, array);
                        m88Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(m88Var.o());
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
