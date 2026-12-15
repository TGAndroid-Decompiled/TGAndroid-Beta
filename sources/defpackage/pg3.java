package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class pg3 {
    public static final yk9 a = new yk9("CLOSED", (byte) 1);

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
                        qg3.d(qdVar, iArr, irVarArr);
                        c(qdVar, iArr, qdVar2, irVarArr[0], irVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", pg3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(qdVar, iArr, qdVar2, yn4.e, tn4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int e0 = (qdVar.e0(i) & 255) + ((qdVar.e0(i + 1) & 255) << 8);
                int i2 = i + 4;
                qdVar2.getClass();
                byte[] array = ((ByteBuffer) qdVar.c).array();
                int capacity = ((ByteBuffer) qdVar2.c).capacity();
                int i3 = qdVar2.b + e0;
                if (capacity < i3) {
                    qdVar2.b0(i3 + 1024);
                }
                ((ByteBuffer) qdVar2.c).put(array, i2, e0);
                qdVar2.b += e0;
                iArr[0] = (i2 + e0) << 3;
            }
            if (qdVar.b <= iArr[0] / 8) {
                i0 = true;
                continue;
            }
        } while (!i0);
    }

    public static final Object b(f8a f8aVar, long j, gw4 gw4Var) {
        while (true) {
            f8a f8aVar2 = f8aVar;
            while (true) {
                if (f8aVar2.d >= j && !f8aVar2.d()) {
                    return f8aVar2;
                }
                Object objectVolatile = cy.a.getObjectVolatile(f8aVar2, du2.a);
                yk9 yk9Var = a;
                if (objectVolatile == yk9Var) {
                    return yk9Var;
                }
                f8aVar = (f8a) ((du2) objectVolatile);
                if (f8aVar == null) {
                    f8a f8aVar3 = (f8a) gw4Var.invoke(Long.valueOf(f8aVar2.d + 1), f8aVar2);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j2 = du2.a;
                        if (unsafe.compareAndSwapObject(f8aVar2, j2, (Object) null, f8aVar3)) {
                            if (f8aVar2.d()) {
                                f8aVar2.e();
                            }
                            f8aVar2 = f8aVar3;
                        } else if (unsafe.getObjectVolatile(f8aVar2, j2) != null) {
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
                int e = qg3.e(qdVar, iArr, p);
                int c = qg3.c(qdVar, iArr, irVar2);
                int i = qdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = qdVar2.e0(i4);
                    i3++;
                    i4++;
                }
                qdVar2.n0(bArr);
            }
        }
    }
}
