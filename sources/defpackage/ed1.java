package defpackage;

import java.nio.ByteBuffer;
public final class ed1 extends qj0 {
    public final ze3 N;
    public final yd8 O;
    public td4 P;
    public long Q;

    public ed1() {
        super(6);
        this.N = new ze3(1, 0);
        this.O = new yd8();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            ze3 ze3Var = this.N;
            ze3Var.clear();
            yi4 yi4Var = this.c;
            yi4Var.k();
            if (A(yi4Var, ze3Var, 0) == -4 && !ze3Var.isEndOfStream()) {
                long j3 = ze3Var.e;
                this.Q = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.P != null && !z) {
                    ze3Var.c();
                    ByteBuffer byteBuffer = ze3Var.c;
                    String str = swc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        yd8 yd8Var = this.O;
                        yd8Var.L(limit, array);
                        yd8Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(yd8Var.o());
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
    public final int G(gx4 gx4Var) {
        if ("application/x-camera-motion".equals(gx4Var.t)) {
            return hd9.b(4, 0, 0, 0);
        }
        return hd9.b(0, 0, 0, 0);
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (td4) obj;
        }
    }

    @Override
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override
    public final void o() {
        td4 td4Var = this.P;
        if (td4Var != null) {
            td4Var.c();
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        td4 td4Var = this.P;
        if (td4Var != null) {
            td4Var.c();
        }
    }
}
