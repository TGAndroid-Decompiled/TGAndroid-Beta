package defpackage;

import java.nio.ByteBuffer;
public final class e0f extends xg0 {
    public final byte i;

    public e0f(byte b) {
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
    public final h40 a(h40 h40Var) {
        switch (this.i) {
            case 0:
                int i = h40Var.c;
                if (pjf.P(i)) {
                    if (i != 4) {
                        return new h40(h40Var.a, h40Var.b, 4);
                    }
                    return h40.e;
                }
                throw new k40(h40Var);
            default:
                int i2 = h40Var.c;
                if (pjf.P(i2)) {
                    if (i2 != 2) {
                        return new h40(h40Var.a, h40Var.b, 2);
                    }
                    return h40.e;
                }
                throw new k40(h40Var);
        }
    }

    @Override
    public final void g(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0f.g(java.nio.ByteBuffer):void");
    }
}
