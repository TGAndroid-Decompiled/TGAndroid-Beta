package defpackage;

import java.nio.ByteBuffer;
public final class rcc extends zh0 {
    public final byte i;

    public rcc(byte b) {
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
    public final d50 a(d50 d50Var) {
        switch (this.i) {
            case 0:
                int i = d50Var.c;
                if (swc.P(i)) {
                    if (i != 4) {
                        return new d50(d50Var.a, d50Var.b, 4);
                    }
                    return d50.e;
                }
                throw new g50(d50Var);
            default:
                int i2 = d50Var.c;
                if (swc.P(i2)) {
                    if (i2 != 2) {
                        return new d50(d50Var.a, d50Var.b, 2);
                    }
                    return d50.e;
                }
                throw new g50(d50Var);
        }
    }

    @Override
    public final void f(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcc.f(java.nio.ByteBuffer):void");
    }
}
