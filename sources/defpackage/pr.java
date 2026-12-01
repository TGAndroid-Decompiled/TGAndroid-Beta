package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class pr extends r4f {
    public final byte a;

    public pr(byte b) {
        this.a = b;
    }

    public static l64 c(j28 j28Var) {
        String v = j28Var.v();
        v.getClass();
        String v2 = j28Var.v();
        v2.getClass();
        return new l64(v, v2, j28Var.u(), j28Var.u(), Arrays.copyOfRange(j28Var.a, j28Var.b, j28Var.c));
    }

    @Override
    public final fj7 b(hj7 hj7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                ne1 ne1Var = new ne1(byteBuffer.limit(), byteBuffer.array());
                ne1Var.n(12);
                int d = (ne1Var.d() + ne1Var.f(12)) - 4;
                ne1Var.n(44);
                ne1Var.o(ne1Var.f(12));
                ne1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (ne1Var.d() < d) {
                    ne1Var.n(48);
                    int f = ne1Var.f(8);
                    ne1Var.n(4);
                    int d2 = ne1Var.d() + ne1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (ne1Var.d() < d2) {
                        int f2 = ne1Var.f(8);
                        int f3 = ne1Var.f(8);
                        int d3 = ne1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = ne1Var.f(16);
                            ne1Var.n(8);
                            if (f4 == 3) {
                                while (ne1Var.d() < d3) {
                                    int f5 = ne1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    ne1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = ne1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        ne1Var.o(ne1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            ne1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        ne1Var.l(d3 << 3);
                    }
                    ne1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new or(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new fj7(arrayList);
            default:
                return new fj7(c(new j28(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
