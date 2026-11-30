package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class ce3 {
    public static final px5 a = new px5("CLOSED", (byte) 1);

    public static void a(dd ddVar, dd ddVar2) {
        boolean i0;
        int[] iArr = {0};
        do {
            i0 = ddVar.i0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int o0 = ddVar.o0(iArr, 2);
            if (o0 != 0) {
                if (o0 != 1) {
                    if (o0 == 2) {
                        iq[] iqVarArr = new iq[2];
                        de3.d(ddVar, iArr, iqVarArr);
                        c(ddVar, iArr, ddVar2, iqVarArr[0], iqVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ce3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(ddVar, iArr, ddVar2, xk4.e, sk4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (ddVar.g0(i) & 255) + ((ddVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                ddVar2.getClass();
                byte[] array = ((ByteBuffer) ddVar.c).array();
                int capacity = ((ByteBuffer) ddVar2.c).capacity();
                int i3 = ddVar2.b + g0;
                if (capacity < i3) {
                    ddVar2.d0(i3 + 1024);
                }
                ((ByteBuffer) ddVar2.c).put(array, i2, g0);
                ddVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (ddVar.b <= iArr[0] / 8) {
                i0 = true;
                continue;
            }
        } while (!i0);
    }

    public static final Object b(s1a s1aVar, long j, ft4 ft4Var) {
        while (true) {
            s1a s1aVar2 = s1aVar;
            while (true) {
                if (s1aVar2.d >= j && !s1aVar2.d()) {
                    return s1aVar2;
                }
                Object objectVolatile = ex.a.getObjectVolatile(s1aVar2, wr2.a);
                px5 px5Var = a;
                if (objectVolatile == px5Var) {
                    return px5Var;
                }
                s1aVar = (s1a) ((wr2) objectVolatile);
                if (s1aVar == null) {
                    s1a s1aVar3 = (s1a) ft4Var.invoke(Long.valueOf(s1aVar2.d + 1), s1aVar2);
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j2 = wr2.a;
                        if (unsafe.compareAndSwapObject(s1aVar2, j2, (Object) null, s1aVar3)) {
                            if (s1aVar2.d()) {
                                s1aVar2.e();
                            }
                            s1aVar2 = s1aVar3;
                        } else if (unsafe.getObjectVolatile(s1aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(dd ddVar, int[] iArr, dd ddVar2, iq iqVar, iq iqVar2) {
        while (true) {
            int m = iqVar.m(ddVar, iArr);
            if (m == 256) {
                return;
            }
            if (m >= 0 && m <= 255) {
                ddVar2.m0(m);
            } else {
                int e = de3.e(ddVar, iArr, m);
                int c = de3.c(ddVar, iArr, iqVar2);
                int i = ddVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = ddVar2.g0(i4);
                    i3++;
                    i4++;
                }
                ddVar2.n0(bArr);
            }
        }
    }
}
