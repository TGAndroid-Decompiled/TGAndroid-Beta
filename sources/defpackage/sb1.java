package defpackage;

import java.nio.ByteBuffer;
public final class sb1 extends ui0 {
    public final wb3 N;
    public final z68 O;
    public z94 P;
    public long Q;

    public sb1() {
        super(6);
        this.N = new wb3(1, 0);
        this.O = new z68();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            wb3 wb3Var = this.N;
            wb3Var.clear();
            dy3 dy3Var = this.c;
            dy3Var.b();
            if (A(dy3Var, wb3Var, 0) == -4 && !wb3Var.isEndOfStream()) {
                long j3 = wb3Var.e;
                this.Q = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.P != null && !z) {
                    wb3Var.c();
                    ByteBuffer byteBuffer = wb3Var.c;
                    String str = t7f.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        z68 z68Var = this.O;
                        z68Var.L(limit, array);
                        z68Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(z68Var.o());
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
    public final int G(dt4 dt4Var) {
        if ("application/x-camera-motion".equals(dt4Var.t)) {
            return g59.b(4, 0, 0, 0);
        }
        return g59.b(0, 0, 0, 0);
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (z94) obj;
        }
    }

    @Override
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override
    public final void p() {
        z94 z94Var = this.P;
        if (z94Var != null) {
            z94Var.c();
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        z94 z94Var = this.P;
        if (z94Var != null) {
            z94Var.c();
        }
    }
}
