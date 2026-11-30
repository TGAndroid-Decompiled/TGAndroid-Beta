package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class qr extends w1f {
    public final byte a;

    public qr(byte b) {
        this.a = b;
    }

    public static o54 c(b08 b08Var) {
        String v = b08Var.v();
        v.getClass();
        String v2 = b08Var.v();
        v2.getClass();
        return new o54(v, v2, b08Var.u(), b08Var.u(), Arrays.copyOfRange(b08Var.a, b08Var.b, b08Var.c));
    }

    @Override
    public final ch7 b(eh7 eh7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                be1 be1Var = new be1(byteBuffer.limit(), byteBuffer.array());
                be1Var.n(12);
                int d = (be1Var.d() + be1Var.f(12)) - 4;
                be1Var.n(44);
                be1Var.o(be1Var.f(12));
                be1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (be1Var.d() < d) {
                    be1Var.n(48);
                    int f = be1Var.f(8);
                    be1Var.n(4);
                    int d2 = be1Var.d() + be1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (be1Var.d() < d2) {
                        int f2 = be1Var.f(8);
                        int f3 = be1Var.f(8);
                        int d3 = be1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = be1Var.f(16);
                            be1Var.n(8);
                            if (f4 == 3) {
                                while (be1Var.d() < d3) {
                                    int f5 = be1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    be1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = be1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        be1Var.o(be1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            be1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        be1Var.l(d3 << 3);
                    }
                    be1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new pr(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new ch7(arrayList);
            default:
                return new ch7(c(new b08(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
