package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class cg3 {
    public static final qv2 a = new qv2("CLOSED", (byte) 3);

    public static void a(pd pdVar, pd pdVar2) {
        boolean j0;
        int[] iArr = {0};
        do {
            j0 = pdVar.j0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int p0 = pdVar.p0(iArr, 2);
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 == 2) {
                        hr[] hrVarArr = new hr[2];
                        dg3.d(pdVar, iArr, hrVarArr);
                        c(pdVar, iArr, pdVar2, hrVarArr[0], hrVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", cg3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(pdVar, iArr, pdVar2, in4.e, dn4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (pdVar.g0(i) & 255) + ((pdVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                pdVar2.getClass();
                byte[] array = ((ByteBuffer) pdVar.c).array();
                int capacity = ((ByteBuffer) pdVar2.c).capacity();
                int i3 = pdVar2.b + g0;
                if (capacity < i3) {
                    pdVar2.c0(i3 + 1024);
                }
                ((ByteBuffer) pdVar2.c).put(array, i2, g0);
                pdVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (pdVar.b <= iArr[0] / 8) {
                j0 = true;
                continue;
            }
        } while (!j0);
    }

    public static final Object b(y6a y6aVar, long j, rv4 rv4Var) {
        while (true) {
            y6a y6aVar2 = y6aVar;
            while (true) {
                if (y6aVar2.d >= j && !y6aVar2.d()) {
                    return y6aVar2;
                }
                Object objectVolatile = ay.a.getObjectVolatile(y6aVar2, rt2.a);
                qv2 qv2Var = a;
                if (objectVolatile == qv2Var) {
                    return qv2Var;
                }
                y6aVar = (y6a) ((rt2) objectVolatile);
                if (y6aVar == null) {
                    y6a y6aVar3 = (y6a) rv4Var.invoke(Long.valueOf(y6aVar2.d + 1), y6aVar2);
                    while (true) {
                        Unsafe unsafe = ay.a;
                        long j2 = rt2.a;
                        if (unsafe.compareAndSwapObject(y6aVar2, j2, (Object) null, y6aVar3)) {
                            if (y6aVar2.d()) {
                                y6aVar2.e();
                            }
                            y6aVar2 = y6aVar3;
                        } else if (unsafe.getObjectVolatile(y6aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(pd pdVar, int[] iArr, pd pdVar2, hr hrVar, hr hrVar2) {
        while (true) {
            int p = hrVar.p(pdVar, iArr);
            if (p == 256) {
                return;
            }
            if (p >= 0 && p <= 255) {
                pdVar2.n0(p);
            } else {
                int e = dg3.e(pdVar, iArr, p);
                int c = dg3.c(pdVar, iArr, hrVar2);
                int i = pdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = pdVar2.g0(i4);
                    i3++;
                    i4++;
                }
                pdVar2.o0(bArr);
            }
        }
    }
}
