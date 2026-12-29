package defpackage;

import java.nio.ByteBuffer;
public final class tb1 extends ui0 {
    public final xb3 N;
    public final r88 O;
    public aa4 P;
    public long Q;

    public tb1() {
        super(6);
        this.N = new xb3(1, 0);
        this.O = new r88();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            xb3 xb3Var = this.N;
            xb3Var.clear();
            ey3 ey3Var = this.c;
            ey3Var.b();
            if (A(ey3Var, xb3Var, 0) == -4 && !xb3Var.isEndOfStream()) {
                long j3 = xb3Var.e;
                this.Q = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.P != null && !z) {
                    xb3Var.c();
                    ByteBuffer byteBuffer = xb3Var.c;
                    String str = lbf.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        r88 r88Var = this.O;
                        r88Var.L(limit, array);
                        r88Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(r88Var.o());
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
    public final int G(et4 et4Var) {
        if ("application/x-camera-motion".equals(et4Var.t)) {
            return y69.b(4, 0, 0, 0);
        }
        return y69.b(0, 0, 0, 0);
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (aa4) obj;
        }
    }

    @Override
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override
    public final void p() {
        aa4 aa4Var = this.P;
        if (aa4Var != null) {
            aa4Var.c();
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        aa4 aa4Var = this.P;
        if (aa4Var != null) {
            aa4Var.c();
        }
    }
}
