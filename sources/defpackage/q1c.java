package defpackage;

import java.nio.ByteBuffer;
public final class q1c extends mg0 {
    public final byte i;

    public q1c(byte b) {
        this.i = b;
    }

    public static void m(int i, ByteBuffer byteBuffer) {
        int floatToIntBits;
        float f = (float) (i * 4.656612875245797E-10d);
        if (Float.isNaN(f)) {
            floatToIntBits = 0;
        } else {
            floatToIntBits = Float.floatToIntBits(f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override
    public final void d(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q1c.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final t30 h(t30 t30Var) {
        switch (this.i) {
            case 0:
                int i = t30Var.c;
                if (wkc.N(i)) {
                    if (i != 4) {
                        return new t30(t30Var.a, t30Var.b, 4);
                    }
                    return t30.e;
                }
                throw new w30(t30Var);
            default:
                int i2 = t30Var.c;
                if (wkc.N(i2)) {
                    if (i2 != 2) {
                        return new t30(t30Var.a, t30Var.b, 2);
                    }
                    return t30.e;
                }
                throw new w30(t30Var);
        }
    }
}
