package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class qr extends q3f {
    public final byte a;

    public qr(byte b) {
        this.a = b;
    }

    public static q54 c(i18 i18Var) {
        String v = i18Var.v();
        v.getClass();
        String v2 = i18Var.v();
        v2.getClass();
        return new q54(v, v2, i18Var.u(), i18Var.u(), Arrays.copyOfRange(i18Var.a, i18Var.b, i18Var.c));
    }

    @Override
    public final fi7 b(hi7 hi7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                ae1 ae1Var = new ae1(byteBuffer.limit(), byteBuffer.array());
                ae1Var.n(12);
                int d = (ae1Var.d() + ae1Var.f(12)) - 4;
                ae1Var.n(44);
                ae1Var.o(ae1Var.f(12));
                ae1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (ae1Var.d() < d) {
                    ae1Var.n(48);
                    int f = ae1Var.f(8);
                    ae1Var.n(4);
                    int d2 = ae1Var.d() + ae1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (ae1Var.d() < d2) {
                        int f2 = ae1Var.f(8);
                        int f3 = ae1Var.f(8);
                        int d3 = ae1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = ae1Var.f(16);
                            ae1Var.n(8);
                            if (f4 == 3) {
                                while (ae1Var.d() < d3) {
                                    int f5 = ae1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    ae1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = ae1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        ae1Var.o(ae1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            ae1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        ae1Var.l(d3 << 3);
                    }
                    ae1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new pr(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new fi7(arrayList);
            default:
                return new fi7(c(new i18(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
