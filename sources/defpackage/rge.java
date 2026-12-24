package defpackage;

import java.nio.ByteBuffer;
public abstract class rge {
    public static boolean a(d50 d50Var) {
        if (d50Var.a == -1 || d50Var.b == -1) {
            return false;
        }
        int i = d50Var.c;
        if (i != 2 && i != 4) {
            return false;
        }
        return true;
    }

    public static float b(ByteBuffer byteBuffer, boolean z, boolean z2) {
        int i = 32767;
        if (z2) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f = byteBuffer.getFloat();
            if (f < 0.0f) {
                i = 32768;
            }
            return ayc.i(f * i, -32768.0f, 32767.0f);
        } else if (z) {
            short s = byteBuffer.getShort();
            float f2 = s;
            if (s < 0) {
                i = 32768;
            }
            return f2 / i;
        } else {
            return byteBuffer.getFloat();
        }
    }

    public static void c(ByteBuffer byteBuffer, d50 d50Var, ByteBuffer byteBuffer2, d50 d50Var2, sl1 sl1Var, int i, boolean z) {
        boolean z2;
        int i2 = sl1Var.b;
        boolean z3 = true;
        if (d50Var.c == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (d50Var2.c != 2) {
            z3 = false;
        }
        int i3 = sl1Var.a;
        float[] fArr = new float[i3];
        float[] fArr2 = new float[i2];
        for (int i4 = 0; i4 < i; i4++) {
            if (z) {
                int position = byteBuffer2.position();
                for (int i5 = 0; i5 < i2; i5++) {
                    fArr2[i5] = b(byteBuffer2, z3, z3);
                }
                byteBuffer2.position(position);
            }
            for (int i6 = 0; i6 < i3; i6++) {
                fArr[i6] = b(byteBuffer, z2, z3);
            }
            for (int i7 = 0; i7 < i2; i7++) {
                for (int i8 = 0; i8 < i3; i8++) {
                    fArr2[i7] = (sl1Var.c[(i8 * i2) + i7] * fArr[i8]) + fArr2[i7];
                }
                if (z3) {
                    byteBuffer2.putShort((short) ayc.i(fArr2[i7], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(ayc.i(fArr2[i7], -1.0f, 1.0f));
                }
                fArr2[i7] = 0.0f;
            }
        }
    }
}
