package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class dg3 {
    public static final sv2 a = new sv2("CLOSED", (byte) 3);

    public static void a(qd qdVar, qd qdVar2) {
        boolean j0;
        int[] iArr = {0};
        do {
            j0 = qdVar.j0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int p0 = qdVar.p0(iArr, 2);
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 == 2) {
                        hr[] hrVarArr = new hr[2];
                        eg3.d(qdVar, iArr, hrVarArr);
                        c(qdVar, iArr, qdVar2, hrVarArr[0], hrVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", dg3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(qdVar, iArr, qdVar2, jn4.e, en4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (qdVar.g0(i) & 255) + ((qdVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                qdVar2.getClass();
                byte[] array = ((ByteBuffer) qdVar.c).array();
                int capacity = ((ByteBuffer) qdVar2.c).capacity();
                int i3 = qdVar2.b + g0;
                if (capacity < i3) {
                    qdVar2.d0(i3 + 1024);
                }
                ((ByteBuffer) qdVar2.c).put(array, i2, g0);
                qdVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (qdVar.b <= iArr[0] / 8) {
                j0 = true;
                continue;
            }
        } while (!j0);
    }

    public static final Object b(e7a e7aVar, long j, tv4 tv4Var) {
        while (true) {
            e7a e7aVar2 = e7aVar;
            while (true) {
                if (e7aVar2.d >= j && !e7aVar2.d()) {
                    return e7aVar2;
                }
                Object objectVolatile = cy.a.getObjectVolatile(e7aVar2, st2.a);
                sv2 sv2Var = a;
                if (objectVolatile == sv2Var) {
                    return sv2Var;
                }
                e7aVar = (e7a) ((st2) objectVolatile);
                if (e7aVar == null) {
                    e7a e7aVar3 = (e7a) tv4Var.invoke(Long.valueOf(e7aVar2.d + 1), e7aVar2);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j2 = st2.a;
                        if (unsafe.compareAndSwapObject(e7aVar2, j2, (Object) null, e7aVar3)) {
                            if (e7aVar2.d()) {
                                e7aVar2.e();
                            }
                            e7aVar2 = e7aVar3;
                        } else if (unsafe.getObjectVolatile(e7aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(qd qdVar, int[] iArr, qd qdVar2, hr hrVar, hr hrVar2) {
        while (true) {
            int p = hrVar.p(qdVar, iArr);
            if (p == 256) {
                return;
            }
            if (p >= 0 && p <= 255) {
                qdVar2.n0(p);
            } else {
                int e = eg3.e(qdVar, iArr, p);
                int c = eg3.c(qdVar, iArr, hrVar2);
                int i = qdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = qdVar2.g0(i4);
                    i3++;
                    i4++;
                }
                qdVar2.o0(bArr);
            }
        }
    }
}
