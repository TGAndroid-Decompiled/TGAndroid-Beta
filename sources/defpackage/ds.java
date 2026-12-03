package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class ds extends s5f {
    public final byte a;

    public ds(byte b) {
        this.a = b;
    }

    public static h74 c(d38 d38Var) {
        String v = d38Var.v();
        v.getClass();
        String v2 = d38Var.v();
        v2.getClass();
        return new h74(v, v2, d38Var.u(), d38Var.u(), Arrays.copyOfRange(d38Var.a, d38Var.b, d38Var.c));
    }

    @Override
    public final ak7 b(ck7 ck7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                af1 af1Var = new af1(byteBuffer.limit(), byteBuffer.array());
                af1Var.n(12);
                int d = (af1Var.d() + af1Var.f(12)) - 4;
                af1Var.n(44);
                af1Var.o(af1Var.f(12));
                af1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (af1Var.d() < d) {
                    af1Var.n(48);
                    int f = af1Var.f(8);
                    af1Var.n(4);
                    int d2 = af1Var.d() + af1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (af1Var.d() < d2) {
                        int f2 = af1Var.f(8);
                        int f3 = af1Var.f(8);
                        int d3 = af1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = af1Var.f(16);
                            af1Var.n(8);
                            if (f4 == 3) {
                                while (af1Var.d() < d3) {
                                    int f5 = af1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    af1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = af1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        af1Var.o(af1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            af1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        af1Var.l(d3 << 3);
                    }
                    af1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new cs(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new ak7(arrayList);
            default:
                return new ak7(c(new d38(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
