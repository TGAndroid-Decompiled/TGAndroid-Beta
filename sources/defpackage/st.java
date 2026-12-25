package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class st extends hmf {
    public final byte a;

    public st(byte b) {
        this.a = b;
    }

    public static fc4 c(yd8 yd8Var) {
        String v = yd8Var.v();
        v.getClass();
        String v2 = yd8Var.v();
        v2.getClass();
        return new fc4(v, v2, yd8Var.u(), yd8Var.u(), Arrays.copyOfRange(yd8Var.a, yd8Var.b, yd8Var.c));
    }

    @Override
    public final ct7 b(et7 et7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                bh1 bh1Var = new bh1(byteBuffer.limit(), byteBuffer.array());
                bh1Var.n(12);
                int d = (bh1Var.d() + bh1Var.f(12)) - 4;
                bh1Var.n(44);
                bh1Var.o(bh1Var.f(12));
                bh1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (bh1Var.d() < d) {
                    bh1Var.n(48);
                    int f = bh1Var.f(8);
                    bh1Var.n(4);
                    int d2 = bh1Var.d() + bh1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (bh1Var.d() < d2) {
                        int f2 = bh1Var.f(8);
                        int f3 = bh1Var.f(8);
                        int d3 = bh1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = bh1Var.f(16);
                            bh1Var.n(8);
                            if (f4 == 3) {
                                while (bh1Var.d() < d3) {
                                    int f5 = bh1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    bh1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = bh1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        bh1Var.o(bh1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            bh1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        bh1Var.l(d3 << 3);
                    }
                    bh1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new rt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new ct7(arrayList);
            default:
                return new ct7(c(new yd8(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
