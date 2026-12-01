package defpackage;

import java.nio.ByteBuffer;
public final class fyb extends of0 {
    public final byte i;

    public fyb(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fyb.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final v20 h(v20 v20Var) {
        switch (this.i) {
            case 0:
                int i = v20Var.c;
                if (jhc.N(i)) {
                    if (i != 4) {
                        return new v20(v20Var.a, v20Var.b, 4);
                    }
                    return v20.e;
                }
                throw new y20(v20Var);
            default:
                int i2 = v20Var.c;
                if (jhc.N(i2)) {
                    if (i2 != 2) {
                        return new v20(v20Var.a, v20Var.b, 2);
                    }
                    return v20.e;
                }
                throw new y20(v20Var);
        }
    }
}
