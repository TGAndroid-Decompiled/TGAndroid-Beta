package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class pg3 {
    public static final zk9 a = new zk9("CLOSED", (byte) 1);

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
                    c(qdVar, iArr, qdVar2, zn4.e, un4.e);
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

    public static final Object b(g8a g8aVar, long j, hw4 hw4Var) {
        while (true) {
            g8a g8aVar2 = g8aVar;
            while (true) {
                if (g8aVar2.d >= j && !g8aVar2.d()) {
                    return g8aVar2;
                }
                Object objectVolatile = cy.a.getObjectVolatile(g8aVar2, du2.a);
                zk9 zk9Var = a;
                if (objectVolatile == zk9Var) {
                    return zk9Var;
                }
                g8aVar = (g8a) ((du2) objectVolatile);
                if (g8aVar == null) {
                    g8a g8aVar3 = (g8a) hw4Var.invoke(Long.valueOf(g8aVar2.d + 1), g8aVar2);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j2 = du2.a;
                        if (unsafe.compareAndSwapObject(g8aVar2, j2, (Object) null, g8aVar3)) {
                            if (g8aVar2.d()) {
                                g8aVar2.e();
                            }
                            g8aVar2 = g8aVar3;
                        } else if (unsafe.getObjectVolatile(g8aVar2, j2) != null) {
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
