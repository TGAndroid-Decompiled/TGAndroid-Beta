package defpackage;

import java.nio.ByteBuffer;
public final class gd1 extends qj0 {
    public final bf3 N;
    public final ye8 O;
    public vd4 P;
    public long Q;

    public gd1() {
        super(6);
        this.N = new bf3(1, 0);
        this.O = new ye8();
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            bf3 bf3Var = this.N;
            bf3Var.clear();
            aj4 aj4Var = this.c;
            aj4Var.k();
            if (A(aj4Var, bf3Var, 0) == -4 && !bf3Var.isEndOfStream()) {
                long j3 = bf3Var.e;
                this.Q = j3;
                if (j3 < this.x) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.P != null && !z) {
                    bf3Var.c();
                    ByteBuffer byteBuffer = bf3Var.c;
                    String str = ayc.a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        ye8 ye8Var = this.O;
                        ye8Var.L(limit, array);
                        ye8Var.N(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i = 0; i < 3; i++) {
                            fArr2[i] = Float.intBitsToFloat(ye8Var.o());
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
    public final int G(ix4 ix4Var) {
        if ("application/x-camera-motion".equals(ix4Var.t)) {
            return dg9.b(4, 0, 0, 0);
        }
        return dg9.b(0, 0, 0, 0);
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (vd4) obj;
        }
    }

    @Override
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override
    public final void o() {
        vd4 vd4Var = this.P;
        if (vd4Var != null) {
            vd4Var.c();
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        vd4 vd4Var = this.P;
        if (vd4Var != null) {
            vd4Var.c();
        }
    }
}
