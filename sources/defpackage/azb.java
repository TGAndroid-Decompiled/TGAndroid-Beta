package defpackage;

import java.nio.ByteBuffer;
public final class azb extends bg0 {
    public final byte i;

    public azb(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.azb.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final i30 h(i30 i30Var) {
        switch (this.i) {
            case 0:
                int i = i30Var.c;
                if (hic.N(i)) {
                    if (i != 4) {
                        return new i30(i30Var.a, i30Var.b, 4);
                    }
                    return i30.e;
                }
                throw new l30(i30Var);
            default:
                int i2 = i30Var.c;
                if (hic.N(i2)) {
                    if (i2 != 2) {
                        return new i30(i30Var.a, i30Var.b, 2);
                    }
                    return i30.e;
                }
                throw new l30(i30Var);
        }
    }
}
