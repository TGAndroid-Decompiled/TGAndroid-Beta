package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class rs extends clf {
    public final byte a;

    public rs(byte b) {
        this.a = b;
    }

    public static ab4 c(jd8 jd8Var) {
        String v = jd8Var.v();
        v.getClass();
        String v2 = jd8Var.v();
        v2.getClass();
        return new ab4(v, v2, jd8Var.u(), jd8Var.u(), Arrays.copyOfRange(jd8Var.a, jd8Var.b, jd8Var.c));
    }

    @Override
    public final es7 b(gs7 gs7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                eg1 eg1Var = new eg1(byteBuffer.limit(), byteBuffer.array());
                eg1Var.n(12);
                int d = (eg1Var.d() + eg1Var.f(12)) - 4;
                eg1Var.n(44);
                eg1Var.o(eg1Var.f(12));
                eg1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (eg1Var.d() < d) {
                    eg1Var.n(48);
                    int f = eg1Var.f(8);
                    eg1Var.n(4);
                    int d2 = eg1Var.d() + eg1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (eg1Var.d() < d2) {
                        int f2 = eg1Var.f(8);
                        int f3 = eg1Var.f(8);
                        int d3 = eg1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = eg1Var.f(16);
                            eg1Var.n(8);
                            if (f4 == 3) {
                                while (eg1Var.d() < d3) {
                                    int f5 = eg1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    eg1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = eg1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        eg1Var.o(eg1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            eg1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        eg1Var.l(d3 << 3);
                    }
                    eg1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new qs(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new es7(arrayList);
            default:
                return new es7(c(new jd8(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
