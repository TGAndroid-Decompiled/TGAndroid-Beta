package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class df3 {
    public static final ky5 a = new ky5("CLOSED", (byte) 1);

    public static void a(ee eeVar, ee eeVar2) {
        boolean i0;
        int[] iArr = {0};
        do {
            i0 = eeVar.i0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int o0 = eeVar.o0(iArr, 2);
            if (o0 != 0) {
                if (o0 != 1) {
                    if (o0 == 2) {
                        ir[] irVarArr = new ir[2];
                        ef3.d(eeVar, iArr, irVarArr);
                        c(eeVar, iArr, eeVar2, irVarArr[0], irVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", df3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(eeVar, iArr, eeVar2, fl4.e, al4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (eeVar.g0(i) & 255) + ((eeVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                eeVar2.getClass();
                byte[] array = ((ByteBuffer) eeVar.c).array();
                int capacity = ((ByteBuffer) eeVar2.c).capacity();
                int i3 = eeVar2.b + g0;
                if (capacity < i3) {
                    eeVar2.c0(i3 + 1024);
                }
                ((ByteBuffer) eeVar2.c).put(array, i2, g0);
                eeVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (eeVar.b <= iArr[0] / 8) {
                i0 = true;
                continue;
            }
        } while (!i0);
    }

    public static final Object b(a2a a2aVar, long j, kt4 kt4Var) {
        while (true) {
            a2a a2aVar2 = a2aVar;
            while (true) {
                if (a2aVar2.d >= j && !a2aVar2.d()) {
                    return a2aVar2;
                }
                Object objectVolatile = fy.a.getObjectVolatile(a2aVar2, ts2.a);
                ky5 ky5Var = a;
                if (objectVolatile == ky5Var) {
                    return ky5Var;
                }
                a2aVar = (a2a) ((ts2) objectVolatile);
                if (a2aVar == null) {
                    a2a a2aVar3 = (a2a) kt4Var.invoke(Long.valueOf(a2aVar2.d + 1), a2aVar2);
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long j2 = ts2.a;
                        if (unsafe.compareAndSwapObject(a2aVar2, j2, (Object) null, a2aVar3)) {
                            if (a2aVar2.d()) {
                                a2aVar2.e();
                            }
                            a2aVar2 = a2aVar3;
                        } else if (unsafe.getObjectVolatile(a2aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(ee eeVar, int[] iArr, ee eeVar2, ir irVar, ir irVar2) {
        while (true) {
            int m = irVar.m(eeVar, iArr);
            if (m == 256) {
                return;
            }
            if (m >= 0 && m <= 255) {
                eeVar2.m0(m);
            } else {
                int e = ef3.e(eeVar, iArr, m);
                int c = ef3.c(eeVar, iArr, irVar2);
                int i = eeVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = eeVar2.g0(i4);
                    i3++;
                    i4++;
                }
                eeVar2.n0(bArr);
            }
        }
    }
}
