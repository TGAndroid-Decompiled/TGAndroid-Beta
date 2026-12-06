package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
public final class is extends q7f {
    public final byte a;

    public is(byte b) {
        this.a = b;
    }

    public static k74 c(r48 r48Var) {
        String v = r48Var.v();
        v.getClass();
        String v2 = r48Var.v();
        v2.getClass();
        return new k74(v, v2, r48Var.u(), r48Var.u(), Arrays.copyOfRange(r48Var.a, r48Var.b, r48Var.c));
    }

    @Override
    public final rk7 b(tk7 tk7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                ef1 ef1Var = new ef1(byteBuffer.limit(), byteBuffer.array());
                ef1Var.n(12);
                int d = (ef1Var.d() + ef1Var.f(12)) - 4;
                ef1Var.n(44);
                ef1Var.o(ef1Var.f(12));
                ef1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (ef1Var.d() < d) {
                    ef1Var.n(48);
                    int f = ef1Var.f(8);
                    ef1Var.n(4);
                    int d2 = ef1Var.d() + ef1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (ef1Var.d() < d2) {
                        int f2 = ef1Var.f(8);
                        int f3 = ef1Var.f(8);
                        int d3 = ef1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = ef1Var.f(16);
                            ef1Var.n(8);
                            if (f4 == 3) {
                                while (ef1Var.d() < d3) {
                                    int f5 = ef1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    ef1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = ef1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        ef1Var.o(ef1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            ef1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        ef1Var.l(d3 << 3);
                    }
                    ef1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new hs(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new rk7(arrayList);
            default:
                return new rk7(c(new r48(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
