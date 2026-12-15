package defpackage;

import java.nio.ByteBuffer;
public final class o3c extends ng0 {
    public final byte i;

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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3c.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final s30 h(s30 s30Var) {
        switch (this.i) {
            case 0:
                int i = s30Var.c;
                if (smc.N(i)) {
                    if (i != 4) {
                        return new s30(s30Var.a, s30Var.b, 4);
                    }
                    return s30.e;
                }
                throw new v30(s30Var);
            default:
                int i2 = s30Var.c;
                if (smc.N(i2)) {
                    if (i2 != 2) {
                        return new s30(s30Var.a, s30Var.b, 2);
                    }
                    return s30.e;
                }
                throw new v30(s30Var);
        }
    }
}
