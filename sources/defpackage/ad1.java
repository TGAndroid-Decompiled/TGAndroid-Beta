package defpackage;

import java.nio.ByteBuffer;
public final class ad1 extends nj0 {
    public final te3 N;
    public final te8 O;
    public od4 P;
    public long Q;

    public ad1() {
        super(6);
        this.N = new te3(1, 0);
        this.O = new te8();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!j() && this.Q < 100000 + j) {
            te3 te3Var = this.N;
            te3Var.clear();
            ti4 ti4Var = this.c;
            ti4Var.k();
            if (A(ti4Var, te3Var, 0) == -4 && !te3Var.isEndOfStream()) {
                long j3 = te3Var.e;
                this.Q = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.P != null && !z) {
                    te3Var.c();
                    ByteBuffer byteBuffer = te3Var.c;
                    String str = ghe.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        te8 te8Var = this.O;
                        te8Var.L(limit, array);
                        te8Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(te8Var.o());
                        }
                        fArr = fArr2;
                    }
                    if (fArr != null) {
                        this.P.b();
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override
    public final int G(cx4 cx4Var) {
        if ("application/x-camera-motion".equals(cx4Var.t)) {
            return de9.b(4, 0, 0, 0);
        }
        return de9.b(0, 0, 0, 0);
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (od4) obj;
        }
    }

    @Override
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override
    public final void p() {
        od4 od4Var = this.P;
        if (od4Var != null) {
            od4Var.c();
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        od4 od4Var = this.P;
        if (od4Var != null) {
            od4Var.c();
        }
    }
}
