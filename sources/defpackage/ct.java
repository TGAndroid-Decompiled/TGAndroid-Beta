package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class ct extends h1i {
    public final byte a;

    public ct(byte b) {
        this.a = b;
    }

    public static m84 c(r88 r88Var) {
        String v = r88Var.v();
        v.getClass();
        String v2 = r88Var.v();
        v2.getClass();
        return new m84(v, v2, r88Var.u(), r88Var.u(), Arrays.copyOfRange(r88Var.a, r88Var.b, r88Var.c));
    }

    @Override
    public final on7 b(qn7 qn7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                pf1 pf1Var = new pf1(byteBuffer.limit(), byteBuffer.array());
                pf1Var.n(12);
                int d = (pf1Var.d() + pf1Var.f(12)) - 4;
                pf1Var.n(44);
                pf1Var.o(pf1Var.f(12));
                pf1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (pf1Var.d() < d) {
                    pf1Var.n(48);
                    int f = pf1Var.f(8);
                    pf1Var.n(4);
                    int d2 = pf1Var.d() + pf1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (pf1Var.d() < d2) {
                        int f2 = pf1Var.f(8);
                        int f3 = pf1Var.f(8);
                        int d3 = pf1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = pf1Var.f(16);
                            pf1Var.n(8);
                            if (f4 == 3) {
                                while (pf1Var.d() < d3) {
                                    int f5 = pf1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    pf1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = pf1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        pf1Var.o(pf1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            pf1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        pf1Var.l(d3 << 3);
                    }
                    pf1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new bt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new on7(arrayList);
            default:
                return new on7(c(new r88(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
