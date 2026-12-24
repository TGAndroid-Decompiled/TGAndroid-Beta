package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class st extends pnf {
    public final byte a;

    public st(byte b) {
        this.a = b;
    }

    public static hc4 c(ye8 ye8Var) {
        String v = ye8Var.v();
        v.getClass();
        String v2 = ye8Var.v();
        v2.getClass();
        return new hc4(v, v2, ye8Var.u(), ye8Var.u(), Arrays.copyOfRange(ye8Var.a, ye8Var.b, ye8Var.c));
    }

    @Override
    public final qt7 b(st7 st7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                dh1 dh1Var = new dh1(byteBuffer.limit(), byteBuffer.array());
                dh1Var.n(12);
                int d = (dh1Var.d() + dh1Var.f(12)) - 4;
                dh1Var.n(44);
                dh1Var.o(dh1Var.f(12));
                dh1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (dh1Var.d() < d) {
                    dh1Var.n(48);
                    int f = dh1Var.f(8);
                    dh1Var.n(4);
                    int d2 = dh1Var.d() + dh1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (dh1Var.d() < d2) {
                        int f2 = dh1Var.f(8);
                        int f3 = dh1Var.f(8);
                        int d3 = dh1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = dh1Var.f(16);
                            dh1Var.n(8);
                            if (f4 == 3) {
                                while (dh1Var.d() < d3) {
                                    int f5 = dh1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    dh1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = dh1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        dh1Var.o(dh1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            dh1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        dh1Var.l(d3 << 3);
                    }
                    dh1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new rt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new qt7(arrayList);
            default:
                return new qt7(c(new ye8(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
