package defpackage;

import java.nio.ByteBuffer;
public final class eb1 extends oi0 {
    public final ia3 N;
    public final h48 O;
    public z74 P;
    public long Q;

    public eb1() {
        super(6);
        this.N = new ia3(1, 0);
        this.O = new h48();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            ia3 ia3Var = this.N;
            ia3Var.clear();
            oj3 oj3Var = this.c;
            oj3Var.j();
            if (A(oj3Var, ia3Var, 0) == -4 && !ia3Var.isEndOfStream()) {
                long j3 = ia3Var.e;
                this.Q = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.P != null && !z) {
                    ia3Var.c();
                    ByteBuffer byteBuffer = ia3Var.c;
                    String str = pjf.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        h48 h48Var = this.O;
                        h48Var.L(limit, array);
                        h48Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(h48Var.o());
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
    public final int G(qq4 qq4Var) {
        if ("application/x-camera-motion".equals(qq4Var.t)) {
            return dd8.b(4, 0, 0, 0);
        }
        return dd8.b(0, 0, 0, 0);
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (z74) obj;
        }
    }

    @Override
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override
    public final void o() {
        z74 z74Var = this.P;
        if (z74Var != null) {
            z74Var.c();
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        z74 z74Var = this.P;
        if (z74Var != null) {
            z74Var.c();
        }
    }
}
