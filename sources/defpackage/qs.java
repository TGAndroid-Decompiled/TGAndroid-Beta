package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class qs extends kaf {
    public final byte a;

    public qs(byte b) {
        this.a = b;
    }

    public static e84 c(t68 t68Var) {
        String v = t68Var.v();
        v.getClass();
        String v2 = t68Var.v();
        v2.getClass();
        return new e84(v, v2, t68Var.u(), t68Var.u(), Arrays.copyOfRange(t68Var.a, t68Var.b, t68Var.c));
    }

    @Override
    public final lm7 b(nm7 nm7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                nf1 nf1Var = new nf1(byteBuffer.limit(), byteBuffer.array());
                nf1Var.n(12);
                int d = (nf1Var.d() + nf1Var.f(12)) - 4;
                nf1Var.n(44);
                nf1Var.o(nf1Var.f(12));
                nf1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (nf1Var.d() < d) {
                    nf1Var.n(48);
                    int f = nf1Var.f(8);
                    nf1Var.n(4);
                    int d2 = nf1Var.d() + nf1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (nf1Var.d() < d2) {
                        int f2 = nf1Var.f(8);
                        int f3 = nf1Var.f(8);
                        int d3 = nf1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = nf1Var.f(16);
                            nf1Var.n(8);
                            if (f4 == 3) {
                                while (nf1Var.d() < d3) {
                                    int f5 = nf1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    nf1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = nf1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        nf1Var.o(nf1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            nf1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        nf1Var.l(d3 << 3);
                    }
                    nf1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new ps(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new lm7(arrayList);
            default:
                return new lm7(c(new t68(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
