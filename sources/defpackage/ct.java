package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class ct extends pxh {
    public final byte a;

    public ct(byte b) {
        this.a = b;
    }

    public static l84 c(z68 z68Var) {
        String v = z68Var.v();
        v.getClass();
        String v2 = z68Var.v();
        v2.getClass();
        return new l84(v, v2, z68Var.u(), z68Var.u(), Arrays.copyOfRange(z68Var.a, z68Var.b, z68Var.c));
    }

    @Override
    public final jm7 b(lm7 lm7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                of1 of1Var = new of1(byteBuffer.limit(), byteBuffer.array());
                of1Var.n(12);
                int d = (of1Var.d() + of1Var.f(12)) - 4;
                of1Var.n(44);
                of1Var.o(of1Var.f(12));
                of1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (of1Var.d() < d) {
                    of1Var.n(48);
                    int f = of1Var.f(8);
                    of1Var.n(4);
                    int d2 = of1Var.d() + of1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (of1Var.d() < d2) {
                        int f2 = of1Var.f(8);
                        int f3 = of1Var.f(8);
                        int d3 = of1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = of1Var.f(16);
                            of1Var.n(8);
                            if (f4 == 3) {
                                while (of1Var.d() < d3) {
                                    int f5 = of1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    of1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = of1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        of1Var.o(of1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            of1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        of1Var.l(d3 << 3);
                    }
                    of1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new bt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new jm7(arrayList);
            default:
                return new jm7(c(new z68(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
