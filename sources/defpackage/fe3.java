package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class fe3 {
    public static final sy5 a = new sy5("CLOSED", (byte) 1);

    public static void a(ed edVar, ed edVar2) {
        boolean i0;
        int[] iArr = {0};
        do {
            i0 = edVar.i0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int o0 = edVar.o0(iArr, 2);
            if (o0 != 0) {
                if (o0 != 1) {
                    if (o0 == 2) {
                        iq[] iqVarArr = new iq[2];
                        ge3.d(edVar, iArr, iqVarArr);
                        c(edVar, iArr, edVar2, iqVarArr[0], iqVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", fe3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(edVar, iArr, edVar2, cl4.e, xk4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (edVar.g0(i) & 255) + ((edVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                edVar2.getClass();
                byte[] array = ((ByteBuffer) edVar.c).array();
                int capacity = ((ByteBuffer) edVar2.c).capacity();
                int i3 = edVar2.b + g0;
                if (capacity < i3) {
                    edVar2.c0(i3 + 1024);
                }
                ((ByteBuffer) edVar2.c).put(array, i2, g0);
                edVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (edVar.b <= iArr[0] / 8) {
                i0 = true;
                continue;
            }
        } while (!i0);
    }

    public static final Object b(z2a z2aVar, long j, kt4 kt4Var) {
        while (true) {
            z2a z2aVar2 = z2aVar;
            while (true) {
                if (z2aVar2.d >= j && !z2aVar2.d()) {
                    return z2aVar2;
                }
                Object objectVolatile = ex.a.getObjectVolatile(z2aVar2, xr2.a);
                sy5 sy5Var = a;
                if (objectVolatile == sy5Var) {
                    return sy5Var;
                }
                z2aVar = (z2a) ((xr2) objectVolatile);
                if (z2aVar == null) {
                    z2a z2aVar3 = (z2a) kt4Var.invoke(Long.valueOf(z2aVar2.d + 1), z2aVar2);
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j2 = xr2.a;
                        if (unsafe.compareAndSwapObject(z2aVar2, j2, (Object) null, z2aVar3)) {
                            if (z2aVar2.d()) {
                                z2aVar2.e();
                            }
                            z2aVar2 = z2aVar3;
                        } else if (unsafe.getObjectVolatile(z2aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(ed edVar, int[] iArr, ed edVar2, iq iqVar, iq iqVar2) {
        while (true) {
            int m = iqVar.m(edVar, iArr);
            if (m == 256) {
                return;
            }
            if (m >= 0 && m <= 255) {
                edVar2.m0(m);
            } else {
                int e = ge3.e(edVar, iArr, m);
                int c = ge3.c(edVar, iArr, iqVar2);
                int i = edVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = edVar2.g0(i4);
                    i3++;
                    i4++;
                }
                edVar2.n0(bArr);
            }
        }
    }
}
