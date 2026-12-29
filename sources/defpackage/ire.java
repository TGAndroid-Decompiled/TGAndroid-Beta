package defpackage;

import java.nio.ByteBuffer;
public final class ire extends dh0 {
    public final byte i;

    public ire(byte b) {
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
    public final m40 a(m40 m40Var) {
        switch (this.i) {
            case 0:
                int i = m40Var.c;
                if (lbf.P(i)) {
                    if (i != 4) {
                        return new m40(m40Var.a, m40Var.b, 4);
                    }
                    return m40.e;
                }
                throw new p40(m40Var);
            default:
                int i2 = m40Var.c;
                if (lbf.P(i2)) {
                    if (i2 != 2) {
                        return new m40(m40Var.a, m40Var.b, 2);
                    }
                    return m40.e;
                }
                throw new p40(m40Var);
        }
    }

    @Override
    public final void f(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ire.f(java.nio.ByteBuffer):void");
    }
}
