package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class ps extends l8f {
    public final byte a;

    public ps(byte b) {
        this.a = b;
    }

    public static o74 c(z58 z58Var) {
        String v = z58Var.v();
        v.getClass();
        String v2 = z58Var.v();
        v2.getClass();
        return new o74(v, v2, z58Var.u(), z58Var.u(), Arrays.copyOfRange(z58Var.a, z58Var.b, z58Var.c));
    }

    @Override
    public final xl7 b(zl7 zl7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                kf1 kf1Var = new kf1(byteBuffer.limit(), byteBuffer.array());
                kf1Var.n(12);
                int d = (kf1Var.d() + kf1Var.f(12)) - 4;
                kf1Var.n(44);
                kf1Var.o(kf1Var.f(12));
                kf1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (kf1Var.d() < d) {
                    kf1Var.n(48);
                    int f = kf1Var.f(8);
                    kf1Var.n(4);
                    int d2 = kf1Var.d() + kf1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (kf1Var.d() < d2) {
                        int f2 = kf1Var.f(8);
                        int f3 = kf1Var.f(8);
                        int d3 = kf1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = kf1Var.f(16);
                            kf1Var.n(8);
                            if (f4 == 3) {
                                while (kf1Var.d() < d3) {
                                    int f5 = kf1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    kf1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = kf1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        kf1Var.o(kf1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            kf1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        kf1Var.l(d3 << 3);
                    }
                    kf1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new os(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new xl7(arrayList);
            default:
                return new xl7(c(new z58(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
