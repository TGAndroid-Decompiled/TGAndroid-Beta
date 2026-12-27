package defpackage;

import java.nio.ByteBuffer;
public final class gxd extends wh0 {
    public final byte i;

    public gxd(byte b) {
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
    public final b50 a(b50 b50Var) {
        switch (this.i) {
            case 0:
                int i = b50Var.c;
                if (ghe.P(i)) {
                    if (i != 4) {
                        return new b50(b50Var.a, b50Var.b, 4);
                    }
                    return b50.e;
                }
                throw new e50(b50Var);
            default:
                int i2 = b50Var.c;
                if (ghe.P(i2)) {
                    if (i2 != 2) {
                        return new b50(b50Var.a, b50Var.b, 2);
                    }
                    return b50.e;
                }
                throw new e50(b50Var);
        }
    }

    @Override
    public final void f(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxd.f(java.nio.ByteBuffer):void");
    }
}
