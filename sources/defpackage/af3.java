package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class af3 {
    public static final yd3 a = new yd3("CLOSED", (byte) 2);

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
                        hq[] hqVarArr = new hq[2];
                        bf3.d(ddVar, iArr, hqVarArr);
                        c(ddVar, iArr, ddVar2, hqVarArr[0], hqVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", af3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(ddVar, iArr, ddVar2, am4.e, vl4.e);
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

    public static final Object b(b4a b4aVar, long j, hu4 hu4Var) {
        while (true) {
            b4a b4aVar2 = b4aVar;
            while (true) {
                if (b4aVar2.d >= j && !b4aVar2.d()) {
                    return b4aVar2;
                }
                Object objectVolatile = dx.a.getObjectVolatile(b4aVar2, qs2.a);
                yd3 yd3Var = a;
                if (objectVolatile == yd3Var) {
                    return yd3Var;
                }
                b4aVar = (b4a) ((qs2) objectVolatile);
                if (b4aVar == null) {
                    b4a b4aVar3 = (b4a) hu4Var.invoke(Long.valueOf(b4aVar2.d + 1), b4aVar2);
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j2 = qs2.a;
                        if (unsafe.compareAndSwapObject(b4aVar2, j2, (Object) null, b4aVar3)) {
                            if (b4aVar2.d()) {
                                b4aVar2.e();
                            }
                            b4aVar2 = b4aVar3;
                        } else if (unsafe.getObjectVolatile(b4aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(dd ddVar, int[] iArr, dd ddVar2, hq hqVar, hq hqVar2) {
        while (true) {
            int p = hqVar.p(ddVar, iArr);
            if (p == 256) {
                return;
            }
            if (p >= 0 && p <= 255) {
                ddVar2.m0(p);
            } else {
                int e = bf3.e(ddVar, iArr, p);
                int c = bf3.c(ddVar, iArr, hqVar2);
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
