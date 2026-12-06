package defpackage;

import java.nio.ByteBuffer;
public final class v0c extends hg0 {
    public final byte i;

    public v0c(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v0c.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final o30 h(o30 o30Var) {
        switch (this.i) {
            case 0:
                int i = o30Var.c;
                if (dkc.N(i)) {
                    if (i != 4) {
                        return new o30(o30Var.a, o30Var.b, 4);
                    }
                    return o30.e;
                }
                throw new r30(o30Var);
            default:
                int i2 = o30Var.c;
                if (dkc.N(i2)) {
                    if (i2 != 2) {
                        return new o30(o30Var.a, o30Var.b, 2);
                    }
                    return o30.e;
                }
                throw new r30(o30Var);
        }
    }
}
