package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class dj3 {
    public static final cv3 a = new cv3("CLOSED", (byte) 3);

    public static void a(rd rdVar, rd rdVar2) {
        boolean o0;
        int[] iArr = {0};
        do {
            o0 = rdVar.o0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int u0 = rdVar.u0(iArr, 2);
            if (u0 != 0) {
                if (u0 != 1) {
                    if (u0 == 2) {
                        jr[] jrVarArr = new jr[2];
                        ej3.d(rdVar, iArr, jrVarArr);
                        c(rdVar, iArr, rdVar2, jrVarArr[0], jrVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", dj3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(rdVar, iArr, rdVar2, rr4.e, mr4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int l0 = (rdVar.l0(i) & 255) + ((rdVar.l0(i + 1) & 255) << 8);
                int i2 = i + 4;
                rdVar2.getClass();
                byte[] array = ((ByteBuffer) rdVar.c).array();
                int capacity = ((ByteBuffer) rdVar2.c).capacity();
                int i3 = rdVar2.b + l0;
                if (capacity < i3) {
                    rdVar2.i0(i3 + 1024);
                }
                ((ByteBuffer) rdVar2.c).put(array, i2, l0);
                rdVar2.b += l0;
                iArr[0] = (i2 + l0) << 3;
            }
            if (rdVar.b <= iArr[0] / 8) {
                o0 = true;
                continue;
            }
        } while (!o0);
    }

    public static final Object b(bga bgaVar, long j, l05 l05Var) {
        while (true) {
            bga bgaVar2 = bgaVar;
            while (true) {
                if (bgaVar2.d >= j && !bgaVar2.d()) {
                    return bgaVar2;
                }
                Object objectVolatile = ey.a.getObjectVolatile(bgaVar2, jv2.a);
                cv3 cv3Var = a;
                if (objectVolatile == cv3Var) {
                    return cv3Var;
                }
                bgaVar = (bga) ((jv2) objectVolatile);
                if (bgaVar == null) {
                    bga bgaVar3 = (bga) l05Var.invoke(Long.valueOf(bgaVar2.d + 1), bgaVar2);
                    while (true) {
                        Unsafe unsafe = ey.a;
                        long j2 = jv2.a;
                        if (unsafe.compareAndSwapObject(bgaVar2, j2, (Object) null, bgaVar3)) {
                            if (bgaVar2.d()) {
                                bgaVar2.e();
                            }
                            bgaVar2 = bgaVar3;
                        } else if (unsafe.getObjectVolatile(bgaVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(rd rdVar, int[] iArr, rd rdVar2, jr jrVar, jr jrVar2) {
        while (true) {
            int q = jrVar.q(rdVar, iArr);
            if (q == 256) {
                return;
            }
            if (q >= 0 && q <= 255) {
                rdVar2.s0(q);
            } else {
                int e = ej3.e(rdVar, iArr, q);
                int c = ej3.c(rdVar, iArr, jrVar2);
                int i = rdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = rdVar2.l0(i4);
                    i3++;
                    i4++;
                }
                rdVar2.t0(bArr);
            }
        }
    }
}
