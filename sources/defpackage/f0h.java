package defpackage;

import java.nio.ByteBuffer;
public abstract class f0h {
    public static defpackage.wd9 a(java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f0h.a(java.nio.ByteBuffer):wd9");
    }

    public static int b(int i, ByteBuffer byteBuffer) {
        boolean z;
        boolean z2;
        boolean z3;
        while (true) {
            boolean z4 = false;
            if (i <= byteBuffer.limit() - 4) {
                int i2 = byteBuffer.getInt(i);
                int i3 = i2 & (-256);
                if (i3 == 256) {
                    break;
                }
                if (i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a7i.p("Invalid Nal units", z3);
                int i4 = i2 & 255;
                if (i4 == 1) {
                    return i + 1;
                }
                if (i4 == 0) {
                    z4 = true;
                }
                a7i.p("Invalid Nal units", z4);
                i++;
            } else {
                if (i <= byteBuffer.limit() - 3) {
                    if (byteBuffer.getShort(i) == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a7i.p("Invalid NAL units", z2);
                    byte b = byteBuffer.get(i + 2);
                    if (b != 1) {
                        if (b == 0) {
                            z4 = true;
                        }
                        a7i.p("Invalid NAL units", z4);
                    }
                } else {
                    while (i < byteBuffer.limit()) {
                        if (byteBuffer.get(i) == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a7i.p("Invalid NAL units", z);
                        i++;
                    }
                }
                return byteBuffer.limit();
            }
        }
        return i;
    }
}
