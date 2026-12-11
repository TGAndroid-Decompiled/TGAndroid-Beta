package defpackage;

import java.nio.ByteBuffer;
public final class nb1 extends ei0 {
    public final zb3 K;
    public final o58 L;
    public w84 M;
    public long N;

    public nb1() {
        super(6);
        this.K = new zb3(1, 0);
        this.L = new o58();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            zb3 zb3Var = this.K;
            zb3Var.clear();
            bq4 bq4Var = this.c;
            bq4Var.b();
            if (A(bq4Var, zb3Var, 0) == -4 && !zb3Var.isEndOfStream()) {
                long j3 = zb3Var.e;
                this.N = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.M != null && !z) {
                    zb3Var.c();
                    ByteBuffer byteBuffer = zb3Var.c;
                    String str = nkc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        o58 o58Var = this.L;
                        o58Var.L(limit, array);
                        o58Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(o58Var.o());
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
            this.M = (w84) obj;
        }
    }

    @Override
    public final void q() {
        w84 w84Var = this.M;
        if (w84Var != null) {
            w84Var.c();
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        w84 w84Var = this.M;
        if (w84Var != null) {
            w84Var.c();
        }
    }
}
