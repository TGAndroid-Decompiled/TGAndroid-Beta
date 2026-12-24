package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class qs extends rdf {
    public final byte a;

    public qs(byte b) {
        this.a = b;
    }

    public static b84 c(m88 m88Var) {
        String v = m88Var.v();
        v.getClass();
        String v2 = m88Var.v();
        v2.getClass();
        return new b84(v, v2, m88Var.u(), m88Var.u(), Arrays.copyOfRange(m88Var.a, m88Var.b, m88Var.c));
    }

    @Override
    public final pn7 b(rn7 rn7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                jf1 jf1Var = new jf1(byteBuffer.limit(), byteBuffer.array());
                jf1Var.n(12);
                int d = (jf1Var.d() + jf1Var.f(12)) - 4;
                jf1Var.n(44);
                jf1Var.o(jf1Var.f(12));
                jf1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (jf1Var.d() < d) {
                    jf1Var.n(48);
                    int f = jf1Var.f(8);
                    jf1Var.n(4);
                    int d2 = jf1Var.d() + jf1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (jf1Var.d() < d2) {
                        int f2 = jf1Var.f(8);
                        int f3 = jf1Var.f(8);
                        int d3 = jf1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = jf1Var.f(16);
                            jf1Var.n(8);
                            if (f4 == 3) {
                                while (jf1Var.d() < d3) {
                                    int f5 = jf1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    jf1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = jf1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        jf1Var.o(jf1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            jf1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        jf1Var.l(d3 << 3);
                    }
                    jf1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new ps(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new pn7(arrayList);
            default:
                return new pn7(c(new m88(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
