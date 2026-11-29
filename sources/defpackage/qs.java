package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class qs extends i2f {
    public final byte a;

    public qs(byte b) {
        this.a = b;
    }

    public static j64 c(n08 n08Var) {
        String v = n08Var.v();
        v.getClass();
        String v2 = n08Var.v();
        v2.getClass();
        return new j64(v, v2, n08Var.u(), n08Var.u(), Arrays.copyOfRange(n08Var.a, n08Var.b, n08Var.c));
    }

    @Override
    public final yh7 b(ai7 ai7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                ze1 ze1Var = new ze1(byteBuffer.limit(), byteBuffer.array());
                ze1Var.n(12);
                int d = (ze1Var.d() + ze1Var.f(12)) - 4;
                ze1Var.n(44);
                ze1Var.o(ze1Var.f(12));
                ze1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (ze1Var.d() < d) {
                    ze1Var.n(48);
                    int f = ze1Var.f(8);
                    ze1Var.n(4);
                    int d2 = ze1Var.d() + ze1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (ze1Var.d() < d2) {
                        int f2 = ze1Var.f(8);
                        int f3 = ze1Var.f(8);
                        int d3 = ze1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = ze1Var.f(16);
                            ze1Var.n(8);
                            if (f4 == 3) {
                                while (ze1Var.d() < d3) {
                                    int f5 = ze1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    ze1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = ze1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        ze1Var.o(ze1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            ze1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        ze1Var.l(d3 << 3);
                    }
                    ze1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new ps(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new yh7(arrayList);
            default:
                return new yh7(c(new n08(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
