package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class qt extends b7h {
    public final byte a;

    public qt(byte b) {
        this.a = b;
    }

    public static ac4 c(te8 te8Var) {
        String v = te8Var.v();
        v.getClass();
        String v2 = te8Var.v();
        v2.getClass();
        return new ac4(v, v2, te8Var.u(), te8Var.u(), Arrays.copyOfRange(te8Var.a, te8Var.b, te8Var.c));
    }

    @Override
    public final mt7 b(ot7 ot7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                xg1 xg1Var = new xg1(byteBuffer.limit(), byteBuffer.array());
                xg1Var.n(12);
                int d = (xg1Var.d() + xg1Var.f(12)) - 4;
                xg1Var.n(44);
                xg1Var.o(xg1Var.f(12));
                xg1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (xg1Var.d() < d) {
                    xg1Var.n(48);
                    int f = xg1Var.f(8);
                    xg1Var.n(4);
                    int d2 = xg1Var.d() + xg1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (xg1Var.d() < d2) {
                        int f2 = xg1Var.f(8);
                        int f3 = xg1Var.f(8);
                        int d3 = xg1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = xg1Var.f(16);
                            xg1Var.n(8);
                            if (f4 == 3) {
                                while (xg1Var.d() < d3) {
                                    int f5 = xg1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    xg1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = xg1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        xg1Var.o(xg1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            xg1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        xg1Var.l(d3 << 3);
                    }
                    xg1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new pt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new mt7(arrayList);
            default:
                return new mt7(c(new te8(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
