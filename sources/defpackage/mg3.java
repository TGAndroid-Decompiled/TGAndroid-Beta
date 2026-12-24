package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class mg3 {
    public static final kf3 a = new kf3("CLOSED", (byte) 2);

    public static void a(qd qdVar, qd qdVar2) {
        boolean i0;
        int[] iArr = {0};
        do {
            i0 = qdVar.i0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int o0 = qdVar.o0(iArr, 2);
            if (o0 != 0) {
                if (o0 != 1) {
                    if (o0 == 2) {
                        ir[] irVarArr = new ir[2];
                        ng3.d(qdVar, iArr, irVarArr);
                        c(qdVar, iArr, qdVar2, irVarArr[0], irVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", mg3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(qdVar, iArr, qdVar2, wn4.e, rn4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int f0 = (qdVar.f0(i) & 255) + ((qdVar.f0(i + 1) & 255) << 8);
                int i2 = i + 4;
                qdVar2.getClass();
                byte[] array = ((ByteBuffer) qdVar.c).array();
                int capacity = ((ByteBuffer) qdVar2.c).capacity();
                int i3 = qdVar2.b + f0;
                if (capacity < i3) {
                    qdVar2.c0(i3 + 1024);
                }
                ((ByteBuffer) qdVar2.c).put(array, i2, f0);
                qdVar2.b += f0;
                iArr[0] = (i2 + f0) << 3;
            }
            if (qdVar.b <= iArr[0] / 8) {
                i0 = true;
                continue;
            }
        } while (!i0);
    }

    public static final Object b(daa daaVar, long j, ow4 ow4Var) {
        while (true) {
            daa daaVar2 = daaVar;
            while (true) {
                if (daaVar2.d >= j && !daaVar2.d()) {
                    return daaVar2;
                }
                Object objectVolatile = cy.a.getObjectVolatile(daaVar2, bu2.a);
                kf3 kf3Var = a;
                if (objectVolatile == kf3Var) {
                    return kf3Var;
                }
                daaVar = (daa) ((bu2) objectVolatile);
                if (daaVar == null) {
                    daa daaVar3 = (daa) ow4Var.invoke(Long.valueOf(daaVar2.d + 1), daaVar2);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j2 = bu2.a;
                        if (unsafe.compareAndSwapObject(daaVar2, j2, (Object) null, daaVar3)) {
                            if (daaVar2.d()) {
                                daaVar2.e();
                            }
                            daaVar2 = daaVar3;
                        } else if (unsafe.getObjectVolatile(daaVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(qd qdVar, int[] iArr, qd qdVar2, ir irVar, ir irVar2) {
        while (true) {
            int p = irVar.p(qdVar, iArr);
            if (p == 256) {
                return;
            }
            if (p >= 0 && p <= 255) {
                qdVar2.m0(p);
            } else {
                int e = ng3.e(qdVar, iArr, p);
                int c = ng3.c(qdVar, iArr, irVar2);
                int i = qdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = qdVar2.f0(i4);
                    i3++;
                    i4++;
                }
                qdVar2.n0(bArr);
            }
        }
    }
}
